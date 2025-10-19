package com.example.restaurantapp.model

data class ItemMesa(val itemMenu: ItemMenu, var cantidad: Int) {
    fun calcularSubtotal(): Int = itemMenu.precio * cantidad
}