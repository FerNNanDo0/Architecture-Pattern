package com.example.myappmvc.controller;

import android.view.View;

import com.example.myappmvc.MainActivity;
import com.example.myappmvc.model.NomesUser;

public class MainController {
    NomesUser model;
    MainActivity activity;
    public MainController(MainActivity activity) {
        this.model = new NomesUser(this);
        this.activity = activity;
    }

    // metodo chamado pela ViewActivity
    public void sugerirNome(){
        // disable button
        this.activity.btnSugerir.setEnabled(false);

        // show progress
        this.activity.progressBar.setVisibility(View.VISIBLE);

        // metodo que chama o model para pedir os dados
        model.sugerirNome();
    }


    // metodo chamado pelo model
    public void nomeSugerido(String nome) {

        // passando os dados para a ViewActivity
        this.activity.txtNome.setText(nome);

        // hide progress
        this.activity.progressBar.setVisibility(View.INVISIBLE);
        // enable button
        this.activity.btnSugerir.setEnabled(true);
    }
}
