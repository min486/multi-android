package com.min.multi.android.presentation.post

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.min.multi.android.domain.usecase.GetPostsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostViewModel @Inject constructor(
    private val getPostsUseCase: GetPostsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(PostUiState())
    val uiState = _uiState.asStateFlow()

    private val _sideEffect = MutableSharedFlow<PostSideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()

    init {
        handleIntent(PostIntent.LoadPosts)
    }

    fun handleIntent(intent: PostIntent) {
        when (intent) {
            is PostIntent.LoadPosts -> loadPosts()
            is PostIntent.Retry -> loadPosts()
            is PostIntent.ClickPost -> clickPost(intent.postId)
        }
    }

    private fun loadPosts() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            getPostsUseCase()
                .onSuccess { posts ->
                    _uiState.update { it.copy(isLoading = false, posts = posts) }
                }
                .onFailure { e ->
                    _uiState.update { it.copy(isLoading = false, errorMessage = e.message) }
                    _sideEffect.emit(PostSideEffect.ShowError(e.message ?: "알 수 없는 오류"))
                }
        }
    }

    private fun clickPost(postId: Int) {
        viewModelScope.launch {
            val post = _uiState.value.posts.find { it.id == postId }
            _uiState.update { it.copy(clickedPost = post) }
            _sideEffect.emit(PostSideEffect.NavigateToDetail(postId))
        }
    }
}
