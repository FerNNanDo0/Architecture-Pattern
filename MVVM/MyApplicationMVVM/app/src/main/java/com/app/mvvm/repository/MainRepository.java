package com.app.mvvm.repository;

import com.app.mvvm.model.Cor;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainRepository {

    String[] listColors = {
      "Preto", "Amarelo", "Verde",
        "Rosa", "Roxo", "Vermelho",
        "Marrom", "Laranja", "Azul"
    };
    Cor cor;

    public MainRepository() {
        cor = new Cor();
    }

    public void sugerirNovaCor(ICorCallback drinkCallback){
        ExecutorService executor = Executors.newSingleThreadExecutor();

        // iniciar uma Thread
        executor.execute( () -> {

            try {
                Thread.sleep(1000);

                // ecolhe uma bebida aleartoria
                String escolhida = listColors[new Random().nextInt(listColors.length)];

                // passa a bebida escolhida para o model
                cor.setCor(escolhida);

                drinkCallback.onCorSuggested(cor);

            } catch (InterruptedException ew){
                drinkCallback.onFailed();
                ew.printStackTrace();
            } catch (Exception e){
                drinkCallback.onFailed();
                e.printStackTrace();
            }

        });
    }

}
