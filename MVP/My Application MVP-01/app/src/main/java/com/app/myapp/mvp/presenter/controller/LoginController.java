package com.app.myapp.mvp.presenter.controller;

import android.os.Handler;
public class LoginController {

    public interface LoginControllerDelegate{
        void onSuccess(String response);
        void onFailed();
    }

    public static void requestLogin(String id, String password, LoginControllerDelegate delegate){
        // enviar ID e SENHA para o servidor e aguardar resposta
        // o retorno do servidor pode demorar uns 3 segundos por isso usamos uma "Thread"
        new Handler().postDelayed(() -> {

            // get Response
            delegate.onSuccess("Resposta do servidor, User Info é um jsonObjectString, você precisa fazer uma cobverção!");

        }, 300);
    }
}
