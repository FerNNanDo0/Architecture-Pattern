package com.app.mvvm.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.app.mvvm.databinding.ActivityMainBinding;
import com.app.mvvm.viewmodel.MainViewModel;

public class MainActivity extends AppCompatActivity {
    ActivityMainBinding binding;
    MainViewModel viewModel;
    TextView txtView;
    Button btn;
    ProgressBar progress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //setContentView(R.layout.activity_main);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        //init reference Views
        initObjects();

        // init instance viewModel here
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);

        // observe of progressBar
        viewModel.getProgress().observe(this,
            integer -> progress.setVisibility(integer)
        );

        // observe of colors
        viewModel.getCor().observe(this,
            str -> txtView.setText(str)
        );

        // click btn sugest Cor
        btn.setOnClickListener( click ->
            // solicitar uma cor
            viewModel.sugerirCor()
        );
    }
    private void initObjects(){
        txtView = binding.textView;
        btn = binding.btnSugerir;
        progress = binding.progress;
    }
}