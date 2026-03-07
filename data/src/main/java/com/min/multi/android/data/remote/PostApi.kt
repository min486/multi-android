package com.min.multi.android.data.remote

import com.min.multi.android.data.remote.dto.PostDto
import retrofit2.http.GET

interface PostApi {
    @GET("posts")
    suspend fun getPosts(): List<PostDto>
}
