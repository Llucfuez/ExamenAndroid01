package com.example.examenandroid1

import Categoria
import Estat

data class Tasca(val id: Int,
                 val nom: String,
                 val categoria: Categoria,
                 val data: String,
                 val estat: Estat)
