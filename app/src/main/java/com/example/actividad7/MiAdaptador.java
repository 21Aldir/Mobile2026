package com.example.actividad7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class MiAdaptador extends RecyclerView.Adapter<MiViewHolder> {

    private ArrayList<Personaje> localDataSet;

    public MiAdaptador(ArrayList<Personaje> dataSet) {
        localDataSet = dataSet;
    }

    @Override
    public MiViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        View view = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.text_row_item, viewGroup, false);
        return new MiViewHolder(view);
    }

    @Override
    public void onBindViewHolder(MiViewHolder viewHolder, final int position) {
        // 1. Obtener el objeto Personaje actual
        Personaje personaje = localDataSet.get(position);

        // 2. Llenar la fila principal (el RecyclerView)
        viewHolder.getTextView().setText(personaje.getName());
        Glide.with(viewHolder.itemView.getContext())
                .load(personaje.getPhoto())
                .centerCrop()
                .into(viewHolder.getImageView());

        // 3. Configurar el CLICK para abrir el POP-UP
        viewHolder.itemView.setOnClickListener(v -> {
            // Inflamos el XML del diálogo que creamos antes
            View dialogView = LayoutInflater.from(v.getContext()).inflate(R.layout.dialog_personaje, null);

            // Buscamos los IDs dentro del dialogView
            ImageView img = dialogView.findViewById(R.id.imgDetalle);
            TextView nombre = dialogView.findViewById(R.id.txtNombreDetalle);
            TextView stats = dialogView.findViewById(R.id.txtStatsDetalle);
            TextView info = dialogView.findViewById(R.id.txtInfoDetalle);

            // Seteamos la información del objeto Personaje
            nombre.setText(personaje.getName());
            stats.setText("Ataque: " + personaje.getAttack() + " Defensa: " + personaje.getDefense());
            info.setText(personaje.getDescription());

            // Cargamos la imagen en el pop-up
            Glide.with(v.getContext())
                    .load(personaje.getPhoto())
                    .into(img);

            // Mostramos el Alert con el diseño personalizado
            new AlertDialog.Builder(v.getContext())
                    .setView(dialogView)
                    .setPositiveButton("Cerrar", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return localDataSet.size();
    }

    public void addElemento(Personaje newElement) {
        localDataSet.add(newElement);
        notifyItemInserted(localDataSet.size() - 1);
    }
}