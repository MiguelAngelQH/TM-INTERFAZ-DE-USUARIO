package com.example.gridview
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
class PizzaAdapter(
    private val context: Context,
    private val pizzas: List<Pizza>
) : BaseAdapter() {
    override fun getCount(): Int = pizzas.size
    override fun getItem(position: Int): Any = pizzas[position]
    override fun getItemId(position: Int): Long = position.toLong()
    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View
        val viewHolder: ViewHolder
        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_pizza, parent, false)
            viewHolder = ViewHolder()
            viewHolder.imgPizza = view.findViewById(R.id.imgPizza)
            viewHolder.txtNombre = view.findViewById(R.id.txtNombrePizza)
            view.tag = viewHolder
        } else {
            view = convertView
            viewHolder = view.tag as ViewHolder
        }
        val pizza = pizzas[position]
        viewHolder.imgPizza.setImageResource(pizza.imagenResId)
        viewHolder.txtNombre.text = pizza.nombre
        return view
    }
    private class ViewHolder {
        lateinit var imgPizza: ImageView
        lateinit var txtNombre: TextView
    }
}