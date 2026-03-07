package com.min.multi.android.data.remote.dto

import com.min.multi.android.domain.model.Post
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PostDto(
    @SerialName("userId")
    val userId: Int,
    @SerialName("id")
    val id: Int,
    @SerialName("title")
    val title: String,
    @SerialName("body")
    val body: String
)

fun PostDto.toDomain(): Post = Post(
    userId = userId,
    id = id,
    title = title,
    body = body
)
