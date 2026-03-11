package com.example.listacomida.data

import com.example.listacomida.R
import com.example.listacomida.model.Platillo

class DataSource {
    fun loadPlatillos(): List<Platillo> {
        return listOf<Platillo>(
            Platillo(R.string.desayuno, R.drawable.desayuno, 120.0, 10),
            Platillo(R.string.hamburguer, R.drawable.hamburger, 150.0, 15),
            Platillo(R.string.pizza, R.drawable.pizza, 200.0, 20),
            Platillo(R.string.postre, R.drawable.postre, 80.0, 5),
            Platillo(R.string.pozole, R.drawable.pozole, 100.0, 30),
            Platillo(R.string.tacos, R.drawable.tacos, 90.0, 10)
        )
    }
}