package com.min.multi.android.presentation.post

import com.min.multi.android.domain.model.Post

data class PostUiState(
    val isLoading: Boolean = false,
    val posts: List<Post> = emptyList(),
    val errorMessage: String? = null,
    val clickedPost: Post? = null
)
