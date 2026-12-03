package com.example.listadecompras;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // Componentes
    EditText edtNombre, edtCantidad;
    Button btnAgregar;
    ListView listViewCompras;

    // Lista y adaptador
    ArrayList<Item> lista;
    ShoppingListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Recuperar componentes del XML
        edtNombre = findViewById(R.id.edtNombre);
        edtCantidad = findViewById(R.id.edtCantidad);
        btnAgregar = findViewById(R.id.btnAgregar);
        listViewCompras = findViewById(R.id.listViewCompras);

        // Crear la lista
        lista = new ArrayList<>();

        // Crear el adaptador
        adapter = new ShoppingListAdapter(this, lista);

        // Conectar el adaptador al ListView
        listViewCompras.setAdapter(adapter);

        // Botón para añadir productos
        btnAgregar.setOnClickListener(v -> {

            // Recoger los datos
            String nombre = edtNombre.getText().toString().trim();
            String textoCantidad = edtCantidad.getText().toString().trim();

            // Comprobar campos vacíos
            if (nombre.isEmpty() || textoCantidad.isEmpty()) {
                Toast.makeText(this, "Rellena todos los campos",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                // Convertir cantidad a número
                int cantidad = Integer.parseInt(textoCantidad);

                // Comprobar cantidad positiva
                if (cantidad <= 0) {
                    Toast.makeText(this, "Cantidad incorrecta",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                // Crear producto
                Item nuevoItem = new Item(nombre, cantidad,
                        android.R.drawable.ic_menu_gallery);

                // Añadir producto
                lista.add(nuevoItem);

                // Actualizar ListView
                adapter.notifyDataSetChanged();

                // Limpiar campos
                edtNombre.setText("");
                edtCantidad.setText("");

                Toast.makeText(this, "Producto añadido",
                        Toast.LENGTH_SHORT).show();

            } catch (NumberFormatException e) {
                Toast.makeText(this, "Introduce una cantidad válida",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}