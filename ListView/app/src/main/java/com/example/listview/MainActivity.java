package com.example.listview;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Lista de 10 países europeos
        List<String> data = Arrays.asList(
                "España",
                "Francia",
                "Italia",
                "Alemania",
                "Portugal",
                "Bélgica",
                "Países Bajos",
                "Suecia",
                "Noruega",
                "Grecia"
        );

        // Obtener los elementos visuales
        ListView listView = findViewById(R.id.listView);
        TextView textView = findViewById(R.id.textView);

        // Crear el adaptador
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                data
        );

        // Asignar el adaptador
        listView.setAdapter(adapter);

        // Detectar cuando pulsamos un país
        listView.setOnItemClickListener((parent, view, position, id) -> {

            String paisSeleccionado = data.get(position);

            textView.setText(paisSeleccionado);

        });
    }
}