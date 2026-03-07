package com.min.multi.android.presentation.post

sealed interface PostIntent {
    data object LoadPosts : PostIntent
    data object Retry : PostIntent
    data class ClickPost(val postId: Int) : PostIntent
}
