package com.min.multi.android.data.repository

import com.min.multi.android.data.remote.PostApi
import com.min.multi.android.data.remote.dto.toDomain
import com.min.multi.android.domain.model.Post
import com.min.multi.android.domain.repository.PostRepository
import javax.inject.Inject

class PostRepositoryImpl @Inject constructor(
    private val postApi: PostApi
) : PostRepository {

    override suspend fun getPosts(): Result<List<Post>> {
        return runCatching {
            postApi.getPosts().map { it.toDomain() }
        }
    }
}
