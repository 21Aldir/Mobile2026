package mx.fca.aviones;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AvionAdapter extends RecyclerView.Adapter<AvionHolder> {

    ArrayList<Celda> celdas;
    int cellWidth = ViewGroup.LayoutParams.WRAP_CONTENT;
    int cellHeight = ViewGroup.LayoutParams.WRAP_CONTENT;

    public AvionAdapter(ArrayList<Celda> celdas) {
        this.celdas = celdas;
    }

    public void setCellSize(int cellWidth, int cellHeight) {
        if (this.cellWidth == cellWidth && this.cellHeight == cellHeight) {
            return;
        }
        this.cellWidth = cellWidth;
        this.cellHeight = cellHeight;
        notifyItemRangeChanged(0, getItemCount());
    }

    public void update(ArrayList<Celda> nuevasCeldas) {
        celdas = nuevasCeldas;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AvionHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.avion_view, parent, false);
        applyCellSize(view);
        return new AvionHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AvionHolder holder, int position) {
        applyCellSize(holder.itemView);
        Celda celda = celdas.get(position);
        if (celda.tipo == Celda.Tipo.VACIA) {
            holder.imgAvion.setImageDrawable(null);
        } else {
            holder.imgAvion.setImageResource(celda.getImage());
        }
    }

    @Override
    public int getItemCount() {
        return celdas.size();
    }

    private void applyCellSize(View view) {
        if (cellWidth <= 0 || cellHeight <= 0) {
            return;
        }

        ViewGroup.LayoutParams params = view.getLayoutParams();
        if (params == null) {
            params = new ViewGroup.LayoutParams(cellWidth, cellHeight);
        } else if (params.width == cellWidth && params.height == cellHeight) {
            return;
        } else {
            params.width = cellWidth;
            params.height = cellHeight;
        }
        view.setLayoutParams(params);
    }
}
