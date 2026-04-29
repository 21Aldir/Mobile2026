package com.example.clase12;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

public class AsistenciaAdapter extends BaseAdapter {

    private final Context context;
    private final List<Asistencia> asistencias;

    public AsistenciaAdapter(Context context, List<Asistencia> asistencias) {
        this.context = context;
        this.asistencias = asistencias;
    }

    @Override
    public int getCount() { return asistencias.size(); }

    @Override
    public Asistencia getItem(int position) { return asistencias.get(position); }

    @Override
    public long getItemId(int position) { return asistencias.get(position).id; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(android.R.layout.simple_list_item_1, parent, false);
            holder = new ViewHolder();
            holder.text = convertView.findViewById(android.R.id.text1);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        Asistencia a = asistencias.get(position);
        holder.text.setText(a.fecha + " - " + a.estado);
        return convertView;
    }

    static class ViewHolder {
        TextView text;
    }
}
