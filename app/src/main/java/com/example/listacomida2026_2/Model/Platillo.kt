package com.example.listacomida2026_2.Model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Platillo(
    @StringRes val stringResouceId: Int,
    @DrawableRes val drawableResourceId: Int,
    val precio: String,
    val oferta: String
)
