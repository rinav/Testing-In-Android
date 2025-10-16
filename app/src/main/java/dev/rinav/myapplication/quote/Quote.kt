package dev.rinav.myapplication.quote

import kotlinx.serialization.Serializable

@Serializable
data class Quote(
    val quote: String,
    val author: String
)
