package com.fiap.inovagab.model

data class User(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val role: String = "",
    val points: Long = 0
)