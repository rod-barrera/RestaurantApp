package com.example.restaurantapp

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.restaurantapp.model.CuentaMesa
import com.example.restaurantapp.model.ItemMenu
import com.example.restaurantapp.model.ItemMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var edtCant1: EditText
    private lateinit var edtCant2: EditText
    private lateinit var txtSubtotal1: TextView
    private lateinit var txtSubtotal2: TextView
    private lateinit var txtComida: TextView
    private lateinit var txtPropina: TextView
    private lateinit var txtTotal: TextView
    private lateinit var swtPropina: Switch

    private val formatoCLP: NumberFormat = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    private val cuenta = CuentaMesa(aceptaPropina = true)

    private val pastel = ItemMenu("Pastel de Choclo", 12000)
    private val cazuela = ItemMenu("Cazuela", 10000)

    private val item1 = ItemMesa(pastel, 0)
    private val item2 = ItemMesa(cazuela, 0)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtCant1 = findViewById(R.id.edtCant1)
        edtCant2 = findViewById(R.id.edtCant2)
        txtSubtotal1 = findViewById(R.id.txtSubtotal1)
        txtSubtotal2 = findViewById(R.id.txtSubtotal2)
        txtComida = findViewById(R.id.txtComida)
        txtPropina = findViewById(R.id.txtPropina)
        txtTotal = findViewById(R.id.txtTotal)
        swtPropina = findViewById(R.id.swtPropina)

        cuenta.agregarItem(item1)
        cuenta.agregarItem(item2)

        edtCant1.addSimpleTextChangedListener { cantidad ->
            item1.cantidad = cantidad
            actualizarMontos()
        }

        edtCant2.addSimpleTextChangedListener { cantidad ->
            item2.cantidad = cantidad
            actualizarMontos()
        }

        swtPropina.setOnCheckedChangeListener { _, isChecked ->
            cuenta.aceptaPropina = isChecked
            actualizarMontos()
        }

        actualizarMontos()
    }

    private fun actualizarMontos() {
        txtSubtotal1.text = formatoCLP.format(item1.calcularSubtotal())
        txtSubtotal2.text = formatoCLP.format(item2.calcularSubtotal())

        val comida = cuenta.calcularTotalSinPropina()
        val propina = cuenta.calcularPropina()
        val total = cuenta.calcularTotalConPropina()

        txtComida.text = formatoCLP.format(comida)
        txtPropina.text = formatoCLP.format(propina)
        txtTotal.text = formatoCLP.format(total)
    }

    private fun EditText.addSimpleTextChangedListener(afterChanged: (Int) -> Unit) {
        this.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val n = s?.toString()?.toIntOrNull() ?: 0
                afterChanged(n)
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }
}