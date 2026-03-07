package com.min.multi.android.domain.usecase

import com.min.multi.android.domain.model.Post
import com.min.multi.android.domain.repository.PostRepository
import javax.inject.Inject

class GetPostsUseCase @Inject constructor(
    private val repository: PostRepository
) {
    suspend operator fun invoke(): Result<List<Post>> {
        return repository.getPosts()
    }
}
