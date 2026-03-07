package com.min.multi.android.presentation.post

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.min.multi.android.domain.model.Post

@Composable
fun PostScreen(
    onNavigateToDetail: (Int) -> Unit,
    postViewModel: PostViewModel = hiltViewModel()
) {
    val uiState by postViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        postViewModel.sideEffect.collect { effect ->
            when (effect) {
                is PostSideEffect.NavigateToDetail -> onNavigateToDetail(effect.postId)
                is PostSideEffect.ShowError -> {}
            }
        }
    }

    when {
        uiState.isLoading -> {
            Box(modifier = Modifier.fillMaxSize()) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
        }
        uiState.errorMessage != null -> {

        }
        else -> PostList(
            posts = uiState.posts,
            onPostClick = { postViewModel.handleIntent(PostIntent.ClickPost(it)) }
        )
    }
}

@Composable
fun PostList(
    posts: List<Post>,
    onPostClick: (Int) -> Unit
) {
    LazyColumn {
        items(
            items = posts,
            key = { it.id }
        ) { post ->
            PostItem(
                post = post,
                onClick = { onPostClick(post.id) }
            )
        }
    }
}

@Composable
fun PostItem(
    post: Post,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = post.title
            )
        }
    }
}
