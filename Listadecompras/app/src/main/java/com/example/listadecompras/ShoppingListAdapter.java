package com.example.listadecompras;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class ShoppingListAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Item> lista;

    // Constructor
    public ShoppingListAdapter(Context context, ArrayList<Item> lista) {
        this.context = context;
        this.lista = lista;
    }

    // Número de elementos
    @Override
    public int getCount() {
        return lista.size();
    }

    // Obtener un elemento
    @Override
    public Item getItem(int position) {
        return lista.get(position);
    }

    // Obtener el identificador
    @Override
    public long getItemId(int position) {
        return position;
    }

    // Mostrar cada elemento
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_shopping, parent, false);
        }

        // Buscar los componentes del XML
        ImageView imgProducto = convertView.findViewById(R.id.imgProducto);
        TextView txtNombre = convertView.findViewById(R.id.txtNombre);
        TextView txtCantidad = convertView.findViewById(R.id.txtCantidad);
        Button btnEliminar = convertView.findViewById(R.id.btnEliminar);

        // Obtener el producto actual
        Item item = lista.get(position);

        // Colocar los datos en pantalla
        imgProducto.setImageResource(item.getImagen());
        txtNombre.setText(item.getNombre());
        txtCantidad.setText("Cantidad: " + item.getCantidad() + " unidades");

        // Eliminar producto
        btnEliminar.setOnClickListener(v -> {
            lista.remove(item);
            notifyDataSetChanged();
        });

        return convertView;
    }
}