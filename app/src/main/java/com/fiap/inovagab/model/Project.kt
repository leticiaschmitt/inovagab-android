package com.fiap.inovagab.model

data class Project(
    val id: String = "",
    val name: String = "",
    val responsible: String = "",
    val status: String = "EM_ANDAMENTO",
    val progress: Int = 0,
    val investment: Double = 0.0,
    val expectedReturn: Double = 0.0
)