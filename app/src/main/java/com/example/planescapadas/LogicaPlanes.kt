package com.example.planescapadas

object LogicaPlanes {
    fun esValido(titulo: String, ciudad: String): Boolean {
        // TODO EXAMEN A1
        return titulo.trim().length >= 3 && ciudad.trim().isNotEmpty()
    }

    fun filtrar(planes: List<Plan>, consulta: String): List<Plan> {
        // TODO EXAMEN A2
        val query = consulta.trim()
        if (query.isEmpty()) return planes
        return planes.filter {
            it.titulo.contains(query, ignoreCase = true) || it.ciudad.contains(query, ignoreCase = true)
        }
    }
}
