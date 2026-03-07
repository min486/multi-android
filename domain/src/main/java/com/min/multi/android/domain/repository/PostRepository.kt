package com.min.multi.android.domain.repository

import com.min.multi.android.domain.model.Post

interface PostRepository {
    suspend fun getPosts(): Result<List<Post>>
}
