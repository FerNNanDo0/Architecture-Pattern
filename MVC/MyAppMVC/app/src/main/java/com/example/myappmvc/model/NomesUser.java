package com.example.myappmvc.model;

import android.os.Handler;
import android.os.Looper;

import com.example.myappmvc.controller.MainController;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NomesUser {

    String[] listNomes = {
        "Fernando", "João", "Leandro", "Fabricio",
          "Marcio", "Paulo", "Vanessa", "Joana", "Julia",
          "Patricia", "Fernanda", "Jeniffer", "Eduarda"
    };

    MainController controller;

    String nome;

    public NomesUser(MainController mainController) {
        this.controller = mainController;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // generate names -> chamado pelo controller
    public void sugerirNome(){
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute( () -> {

            try{
                Thread.sleep(1500);
            }catch (InterruptedException e){
                e.printStackTrace();
            }

            setNome( listNomes[new Random().nextInt(listNomes.length)] );

            handler.post(() -> {
                // passa os dados para o controller
                controller.nomeSugerido(getNome());
            });

        });
    }
}
