package com.example.listacomida2026_2.Data

import com.example.listacomida2026_2.Model.Platillo
import com.example.listacomida2026_2.R

class DataSource {

    fun LoadPlatillos(): List<Platillo> {
        return listOf(

            Platillo(R.string.desayuno, R.drawable.desayuno, "$80", "2x1"),
            Platillo(R.string.hamburger, R.drawable.hamburger, "$95", "20% OFF"),
            Platillo(R.string.pizza, R.drawable.pizza, "$120", "Combo"),
            Platillo(R.string.postre, R.drawable.postre, "$60", "10% OFF"),
            Platillo(R.string.pozole, R.drawable.pozole, "$110", "Especial"),
            Platillo(R.string.tacos, R.drawable.tacos, "$75", "3x2")

        )
    }
}