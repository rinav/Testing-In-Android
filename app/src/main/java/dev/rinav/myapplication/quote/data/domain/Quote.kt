package dev.rinav.myapplication.quote.data.domain

import kotlinx.serialization.Serializable

@Serializable
data class Quote(
    val quote: String,
    val author: String
)