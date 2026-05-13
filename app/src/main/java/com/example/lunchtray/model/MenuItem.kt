package com.example.lunchtray.model

import androidx.annotation.DrawableRes
import java.text.NumberFormat

sealed class MenuItem(
    open val name: String,
    open val description: String,
    open val price: Double,
    open val calories: Int,
    @DrawableRes open val imageRes: Int
) {
    data class EntreeItem(
        override val name: String,
        override val description: String,
        override val price: Double,
        override val calories: Int,
        @DrawableRes override val imageRes: Int
    ) : MenuItem(name, description, price, calories, imageRes)

    data class SideDishItem(
        override val name: String,
        override val description: String,
        override val price: Double,
        override val calories: Int,
        @DrawableRes override val imageRes: Int
    ) : MenuItem(name, description, price, calories, imageRes)

    data class AccompanimentItem(
        override val name: String,
        override val description: String,
        override val price: Double,
        override val calories: Int,
        @DrawableRes override val imageRes: Int
    ) : MenuItem(name, description, price, calories, imageRes)

    fun getFormattedPrice(): String = NumberFormat.getCurrencyInstance().format(price)
}