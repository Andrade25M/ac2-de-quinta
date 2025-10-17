package com.example.ac2;

public class Filme {
    private int id;
    private String titulo;
    private String diretor;
    private int ano;
    private float nota;
    private String genero;
    private boolean viuNoCinema;

    public Filme(int id, String titulo, String diretor, int ano, float nota, String genero, boolean viuNoCinema) {
        this.id = id;
        this.titulo = titulo;
        this.diretor = diretor;
        this.ano = ano;
        this.nota = nota;
        this.genero = genero;
        this.viuNoCinema = viuNoCinema;
    }

    public Filme(String titulo, String diretor, int ano, float nota, String genero, boolean viuNoCinema) {
        this.titulo = titulo;
        this.diretor = diretor;
        this.ano = ano;
        this.nota = nota;
        this.genero = genero;
        this.viuNoCinema = viuNoCinema;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public String getDiretor() { return diretor; }
    public int getAno() { return ano; }
    public float getNota() { return nota; }
    public String getGenero() { return genero; }
    public boolean isViuNoCinema() { return viuNoCinema; }
}
