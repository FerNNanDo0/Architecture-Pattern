package com.app.myapp.mvp.view;

public interface ILoginView {
    void onClear();
    void onShowProgress();
    void onHideProgress();
    void onUpdateLoginResultUserInfo(String nome, int idade);
}
