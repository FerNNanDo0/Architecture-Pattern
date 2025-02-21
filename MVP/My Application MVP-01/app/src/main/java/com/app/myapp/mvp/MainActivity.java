package com.app.myapp.mvp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import com.app.myapp.mvp.view.LoginActivity;

public class MainActivity extends AppCompatActivity {

//  //  ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnLog).setOnClickListener( click -> {
            startActivity(new Intent(this, LoginActivity.class));
        });
    }
}