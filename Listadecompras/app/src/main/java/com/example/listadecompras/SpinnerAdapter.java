package com.example.listadecompras;

public class SpinnerAdapter extends android.widget.BaseAdapter {

    private MainActivity context;

    private String[] nombres = {
            "Manzana",
            "Leche",
            "Pan"
    };

    private int[] imagenes = {
            R.drawable.manzana,
            R.drawable.leche,
            R.drawable.pan
    };

    public SpinnerAdapter(MainActivity context) {
        this.context = context;
    }

    @Override
    public int getCount() {
        return nombres.length;
    }

    @Override
    public Object getItem(int position) {
        return nombres[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public android.view.View getView(int position,
                                     android.view.View convertView,
                                     android.view.ViewGroup parent) {

        return crearVista(position, convertView, parent);
    }

    @Override
    public android.view.View getDropDownView(int position,
                                             android.view.View convertView,
                                             android.view.ViewGroup parent) {

        return crearVista(position, convertView, parent);
    }

    private android.view.View crearVista(int position,
                                         android.view.View convertView,
                                         android.view.ViewGroup parent) {

        if (convertView == null) {
            convertView = android.view.LayoutInflater.from(context)
                    .inflate(R.layout.item_spinner, parent, false);
        }

        android.widget.ImageView img =
                convertView.findViewById(R.id.imgSpinner);

        android.widget.TextView txt =
                convertView.findViewById(R.id.txtSpinner);

        img.setImageResource(imagenes[position]);
        txt.setText(nombres[position]);

        return convertView;
    }
}