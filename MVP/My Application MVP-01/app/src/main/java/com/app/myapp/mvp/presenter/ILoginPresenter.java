package com.app.myapp.mvp.presenter;

public interface ILoginPresenter {

    void clear();
    void showProgress();
    void hideProgress();
    void login(String id, String password);
}
