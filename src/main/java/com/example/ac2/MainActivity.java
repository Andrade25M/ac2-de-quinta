package com.example.ac2;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etTitulo, etDiretor, etAno;
    RatingBar ratingBar;
    Spinner spinnerGenero;
    CheckBox cbCinema;
    Button btnSalvar;
    ListView listView;

    DBHelper dbHelper;
    ArrayList<Filme> listaFilmes;
    FilmeAdapter adapter;
    Filme filmeSelecionado = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etTitulo = findViewById(R.id.etTitulo);
        etDiretor = findViewById(R.id.etDiretor);
        etAno = findViewById(R.id.etAno);
        ratingBar = findViewById(R.id.ratingBar);
        spinnerGenero = findViewById(R.id.spinnerGenero);
        cbCinema = findViewById(R.id.cbCinema);
        btnSalvar = findViewById(R.id.btnSalvar);
        listView = findViewById(R.id.listView);

        dbHelper = new DBHelper(this);

        ArrayAdapter<CharSequence> spinnerAdapter = ArrayAdapter.createFromResource(this,
                R.array.generos_array, android.R.layout.simple_spinner_item);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGenero.setAdapter(spinnerAdapter);

        carregarFilmes();

        btnSalvar.setOnClickListener(v -> salvarOuAtualizar());

        listView.setOnItemClickListener((adapterView, view, i, l) -> {
            filmeSelecionado = listaFilmes.get(i);
            carregarCampos(filmeSelecionado);
        });

        listView.setOnItemLongClickListener((adapterView, view, i, l) -> {
            dbHelper.excluirFilme(listaFilmes.get(i).getId());
            carregarFilmes();
            Toast.makeText(this, "Filme excluído", Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    private void salvarOuAtualizar() {
        String titulo = etTitulo.getText().toString();
        String diretor = etDiretor.getText().toString();
        int ano = Integer.parseInt(etAno.getText().toString());
        float nota = ratingBar.getRating();
        String genero = spinnerGenero.getSelectedItem().toString();
        boolean viuNoCinema = cbCinema.isChecked();

        if (filmeSelecionado == null) {
            Filme filme = new Filme(titulo, diretor, ano, nota, genero, viuNoCinema);
            dbHelper.inserirFilme(filme);
            Toast.makeText(this, "Filme adicionado", Toast.LENGTH_SHORT).show();
        } else {
            filmeSelecionado.setId(filmeSelecionado.getId());
            filmeSelecionado = new Filme(filmeSelecionado.getId(), titulo, diretor, ano, nota, genero, viuNoCinema);
            dbHelper.atualizarFilme(filmeSelecionado);
            Toast.makeText(this, "Filme atualizado", Toast.LENGTH_SHORT).show();
            filmeSelecionado = null;
        }

        limparCampos();
        carregarFilmes();
    }

    private void carregarCampos(Filme filme) {
        etTitulo.setText(filme.getTitulo());
        etDiretor.setText(filme.getDiretor());
        etAno.setText(String.valueOf(filme.getAno()));
        ratingBar.setRating(filme.getNota());
        cbCinema.setChecked(filme.isViuNoCinema());

        ArrayAdapter<CharSequence> adapter = (ArrayAdapter<CharSequence>) spinnerGenero.getAdapter();
        int posicao = adapter.getPosition(filme.getGenero());
        spinnerGenero.setSelection(posicao);
    }

    private void carregarFilmes() {
        listaFilmes = dbHelper.listarFilmes();
        adapter = new FilmeAdapter(this, listaFilmes);
        listView.setAdapter(adapter);
    }

    private void limparCampos() {
        etTitulo.setText("");
        etDiretor.setText("");
        etAno.setText("");
        ratingBar.setRating(0);
        spinnerGenero.setSelection(0);
        cbCinema.setChecked(false);
    }
}
