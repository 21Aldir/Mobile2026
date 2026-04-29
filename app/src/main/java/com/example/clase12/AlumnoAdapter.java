package com.example.clase12;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

public class AlumnoAdapter extends BaseAdapter {

    private final Context context;
    private final List<Alumno> alumnos;

    public AlumnoAdapter(Context context, List<Alumno> alumnos) {
        this.context = context;
        this.alumnos = alumnos;
    }

    @Override
    public int getCount() { return alumnos.size(); }

    @Override
    public Alumno getItem(int position) { return alumnos.get(position); }

    @Override
    public long getItemId(int position) { return alumnos.get(position).id; }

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
        holder.text.setText(alumnos.get(position).nombre);
        return convertView;
    }

    static class ViewHolder {
        TextView text;
    }
}
