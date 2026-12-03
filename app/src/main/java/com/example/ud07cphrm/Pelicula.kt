package com.example.ud07cphrm
import java.io.Serializable
data class Pelicula(
    val id: Long,
    val nombre: String,
    val descripcion: String,
    val imagen: Int,
    val duracion: Int,
    val fecha: Int,
    val nacionalidad: String,


) : Serializable