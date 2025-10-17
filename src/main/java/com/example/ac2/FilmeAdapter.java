package com.example.ac2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.RatingBar;
import android.widget.TextView;

import java.util.ArrayList;

public class FilmeAdapter extends ArrayAdapter<Filme> {

    public FilmeAdapter(Context context, ArrayList<Filme> filmes) {
        super(context, 0, filmes);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Filme filme = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_filme, parent, false);
        }

        TextView tvTitulo = convertView.findViewById(R.id.tvTitulo);
        TextView tvDiretor = convertView.findViewById(R.id.tvDiretor);
        TextView tvAno = convertView.findViewById(R.id.tvAno);
        TextView tvGenero = convertView.findViewById(R.id.tvGenero);
        TextView tvVistoNoCinema = convertView.findViewById(R.id.tvVistoNoCinema);
        RatingBar ratingBar = convertView.findViewById(R.id.ratingBarItem);

        tvTitulo.setText(filme.getTitulo());
        tvDiretor.setText("Diretor: " + filme.getDiretor());
        tvAno.setText("Ano: " + filme.getAno());
        tvGenero.setText("Gênero: " + filme.getGenero());
        ratingBar.setRating(filme.getNota());

        if (filme.isViuNoCinema()) {
            tvVistoNoCinema.setText("Visto no cinema");
        } else {
            tvVistoNoCinema.setText("Não visto no cinema");
        }

        return convertView;
    }
}
