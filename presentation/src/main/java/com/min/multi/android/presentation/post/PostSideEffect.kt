package com.min.multi.android.presentation.post

sealed interface PostSideEffect {
    data class ShowError(val message: String) : PostSideEffect
    data class NavigateToDetail(val postId: Int) : PostSideEffect
}
