package com.app.myapp.mvp.view;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;

import com.app.myapp.mvp.R;
import com.app.myapp.mvp.presenter.ILoginPresenter;
import com.app.myapp.mvp.presenter.LoginPresenter;

public class LoginActivity extends AppCompatActivity implements ILoginView {
    EditText editTextID, editTextPW;
    TextView textViewLoginResultInfo;
    Button btnLogin;
    FrameLayout frameLayout;
    ILoginPresenter iLoginPresenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(com.app.myapp.mvp.R.layout.activity_login);

        // initialize objects
        findView();
        setListener();
        //init presenter
        iLoginPresenter = new LoginPresenter(this);
    }

    private void findView(){
        editTextID = findViewById(R.id.editTextID);
        editTextPW = findViewById(R.id.editTextPW);
        btnLogin = findViewById(R.id.buttonLogin);
        textViewLoginResultInfo = findViewById(R.id.textViewLoginResultInfo);
        frameLayout = findViewById(R.id.frameLayoutProgress);
    }

    private void setListener(){
        // listener BtnLogin
        btnLogin.setOnClickListener( click -> {
            String id = editTextID.getText().toString().trim();
            String password = editTextPW.getText().toString().trim();

            iLoginPresenter.login(id,password);
        });
    }


    // method of interface
    @Override
    public void onClear() {
        editTextID.setText("");
        editTextPW.setText("");
    }

    @Override
    public void onShowProgress() {
        frameLayout.setVisibility(View.VISIBLE);
    }

    @Override
    public void onHideProgress() {
        frameLayout.setVisibility(View.GONE);
    }

    @Override
    public void onUpdateLoginResultUserInfo(String nome, int idade) {
        textViewLoginResultInfo.setText(
                String.format("Bem vindo de volta: %s\nIdade: %s", nome, idade)
        );
    }
}