package com.example.myappmvc;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.example.myappmvc.controller.MainController;
import com.example.myappmvc.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    public TextView txtNome;
    public Button btnSugerir;
    public ProgressBar progressBar;
    MainController controller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //setContentView(R.layout.activity_main);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        //init objects
        startObjects();
    }

    private void startObjects() {
        txtNome = binding.textView;
        btnSugerir = binding.btnSugerir;
        progressBar = binding.progress;

        controller = new MainController(this);

        // click of btn
        btnSugerir.setOnClickListener( click -> {
            controller.sugerirNome();
        });
    }
}