package com.example.gridview

import android.os.Bundle
import android.widget.GridView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val gridView = findViewById<GridView>(R.id.gridViewPizzas)
        val listaPizzas = listOf(
            Pizza("Pizza Margherita", R.drawable.pizza_margherita),
            Pizza("Pizza Pepperoni", R.drawable.pizza_pepperoni),
            Pizza("Pizza Hawaiana", R.drawable.pizza_hawaiana),
            Pizza("Pizza Cuatro Quesos", R.drawable.pizza_cuatro_quesos),
            Pizza("Pizza Vegetariana", R.drawable.pizza_vegetariana),
            Pizza("Pizza Barbacoa", R.drawable.pizza_barbacoa),
            Pizza("Pizza Carbonara", R.drawable.pizza_carbonara),
            Pizza("Pizza Mexicana", R.drawable.pizza_mexicana)
        )
        val adapter = PizzaAdapter(this, listaPizzas)
        gridView.adapter = adapter
        gridView.setOnItemClickListener { _, _, position, _ ->
            val pizzaSeleccionada = listaPizzas[position]
            Toast.makeText(
                this,
                "Has seleccionado: ${pizzaSeleccionada.nombre}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}