package com.example.ac2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "filmes.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_NAME = "filmes";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_TITULO = "titulo";
    private static final String COLUMN_DIRETOR = "diretor";
    private static final String COLUMN_ANO = "ano";
    private static final String COLUMN_NOTA = "nota";
    private static final String COLUMN_GENERO = "genero";
    private static final String COLUMN_VIU_NO_CINEMA = "viuNoCinema";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_TITULO + " TEXT, " +
                COLUMN_DIRETOR + " TEXT, " +
                COLUMN_ANO + " INTEGER, " +
                COLUMN_NOTA + " REAL, " +
                COLUMN_GENERO + " TEXT, " +
                COLUMN_VIU_NO_CINEMA + " INTEGER)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public void inserirFilme(Filme filme) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITULO, filme.getTitulo());
        values.put(COLUMN_DIRETOR, filme.getDiretor());
        values.put(COLUMN_ANO, filme.getAno());
        values.put(COLUMN_NOTA, filme.getNota());
        values.put(COLUMN_GENERO, filme.getGenero());
        values.put(COLUMN_VIU_NO_CINEMA, filme.isViuNoCinema() ? 1 : 0);
        db.insert(TABLE_NAME, null, values);
        db.close();
    }

    public void atualizarFilme(Filme filme) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITULO, filme.getTitulo());
        values.put(COLUMN_DIRETOR, filme.getDiretor());
        values.put(COLUMN_ANO, filme.getAno());
        values.put(COLUMN_NOTA, filme.getNota());
        values.put(COLUMN_GENERO, filme.getGenero());
        values.put(COLUMN_VIU_NO_CINEMA, filme.isViuNoCinema() ? 1 : 0);
        db.update(TABLE_NAME, values, COLUMN_ID + " = ?", new String[]{String.valueOf(filme.getId())});
        db.close();
    }

    public void excluirFilme(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    public ArrayList<Filme> listarFilmes() {
        ArrayList<Filme> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (cursor.moveToFirst()) {
            do {
                Filme filme = new Filme(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getInt(3),
                        cursor.getFloat(4),
                        cursor.getString(5),
                        cursor.getInt(6) == 1
                );
                lista.add(filme);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return lista;
    }
}
