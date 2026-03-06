package com.example.listacomida2026_2.data

import com.example.listacomida2026_2.R
import com.example.listacomida2026_2.model.Platillo

class DataSource {
    fun loadPlatillo(): List<Platillo> {
        return listOf(
            Platillo(R.string.desayuno_name, R.string.desayuno, R.drawable.desayuno, 120.0, 10),
            Platillo(R.string.hamburguer_name, R.string.hamburguer, R.drawable.hamburger, 150.0, 20),
            Platillo(R.string.postre_name, R.string.postre, R.drawable.postre, 70.0, 15),
            Platillo(R.string.pozole_name, R.string.pozole, R.drawable.pozole, 100.0, 30),
            Platillo(R.string.pizza_name, R.string.pizza, R.drawable.pizza, 200.0, 25),
            Platillo(R.string.tacos_name, R.string.tacos, R.drawable.tacos, 90.0, 15),
        )
    }
}