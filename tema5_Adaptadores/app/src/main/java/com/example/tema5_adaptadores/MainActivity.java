package com.example.tema5_adaptadores;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.AdapterView;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;

import com.example.tema5_adaptadores.Adaptador;
import com.example.tema5_adaptadores.Datos;


public class MainActivity extends AppCompatActivity {



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);



// Crear el array de datos
        Datos[] datos = {
                new Datos("Cristian Ospina", "Edad: 19 años"),
                new Datos("Kenneth ortega", "Edad: 31 años"),
                new Datos("Laura Manuela ", "Edad: 21 años"),
                new Datos("Willy Enrique", "Edad: 21 años"),
                new Datos("Alexander Lugo", "Edad: 23 años")
        };



// Localizar el ListView
        ListView lista = findViewById(R.id.listView);



// Insertar la cabecera ANTES del adaptador
        View miCabecera = getLayoutInflater().inflate(
                R.layout.cabecera, lista, false);


        lista.addHeaderView(miCabecera);



// Crear el adaptador personalizado
        Adaptador adaptador = new Adaptador(this, datos);



// Asociar el adaptador al ListView
        lista.setAdapter(adaptador);


        lista.setOnItemClickListener(new AdapterView.OnItemClickListener() {

            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {


                Object elemento = parent.getItemAtPosition(position);


                if (elemento instanceof Datos) {
                    Datos datoSeleccionado = (Datos) elemento;


                    String selectedItem = datoSeleccionado.getTexto1();


                    Toast.makeText(
                            MainActivity.this,
                            "Elemento pulsado: " + selectedItem,
                            Toast.
                                    LENGTH_SHORT
                    ).show();
                }
            }
        });
    }
}