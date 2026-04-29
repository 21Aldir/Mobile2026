package com.example.clase12;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

public class CursoAdapter extends BaseAdapter {

    private final Context context;
    private final List<Curso> cursos;

    public CursoAdapter(Context context, List<Curso> cursos) {
        this.context = context;
        this.cursos = cursos;
    }

    @Override
    public int getCount() { return cursos.size(); }

    @Override
    public Curso getItem(int position) { return cursos.get(position); }

    @Override
    public long getItemId(int position) { return cursos.get(position).id; }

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
        holder.text.setText(cursos.get(position).nombre);
        return convertView;
    }

    static class ViewHolder {
        TextView text;
    }
}
