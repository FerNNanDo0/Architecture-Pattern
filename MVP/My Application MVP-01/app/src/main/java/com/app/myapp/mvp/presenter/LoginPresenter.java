package com.app.myapp.mvp.presenter;

import android.util.Log;
import com.app.myapp.mvp.model.UserInfoModel;
import com.app.myapp.mvp.presenter.controller.LoginController;
import com.app.myapp.mvp.view.ILoginView;

public class LoginPresenter implements ILoginPresenter{

    ILoginView iLoginView;

    public LoginPresenter(ILoginView iLoginView){
        this.iLoginView = iLoginView;
    }

    @Override
    public void clear() {
        iLoginView.onClear();
    }

    @Override
    public void showProgress() {
        iLoginView.onShowProgress();
    }

    @Override
    public void hideProgress() {
        iLoginView.onHideProgress();
    }

    @Override
    public void login(String id, String password) {

        clear();
        showProgress();
        LoginController.requestLogin(id, password,
                new LoginController.LoginControllerDelegate() {
            @Override
            public void onSuccess(String response) {
                Log.i("TAG", "onSuccess: "+response);

                UserInfoModel userInfoModel = new UserInfoModel();
                userInfoModel.setNome("fernando");
                userInfoModel.setIdade(27);

                iLoginView.onUpdateLoginResultUserInfo(userInfoModel.getNome(), userInfoModel.getIdade());
                hideProgress();
            }

            @Override
            public void onFailed() {
                Log.i("TAG", "onFailed");
            }
        });
    }
}
