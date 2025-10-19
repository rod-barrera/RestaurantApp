package com.example.restaurantapp.model

class CuentaMesa(var aceptaPropina: Boolean = true) {
    private val _items = mutableListOf<ItemMesa>()
    val items: MutableList<ItemMesa> get() = _items

    fun agregarItem(itemMesa: ItemMesa) {
        _items.add(itemMesa)
    }

    fun calcularTotalSinPropina(): Int = _items.sumOf { it.calcularSubtotal() }

    fun calcularPropina(): Int =
        if (aceptaPropina) (calcularTotalSinPropina() * 0.10).toInt() else 0

    fun calcularTotalConPropina(): Int =
        calcularTotalSinPropina() + calcularPropina()
}