package com.example.listacomida2026_2.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Platillo(
    @StringRes val nombreResId: Int,
    @StringRes val descripcionResId: Int,
    @DrawableRes val drawableResourceId: Int,
    val precio: Double,
    val descuento: Int
)