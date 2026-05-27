package com.fiap.inovagab.model

data class Idea(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val createdBy: String = "",
    val status: String = "PENDENTE",
    val priority: Int = 0
)