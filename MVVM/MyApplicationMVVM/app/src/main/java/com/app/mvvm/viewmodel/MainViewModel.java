package com.app.mvvm.viewmodel;

import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.app.mvvm.model.Cor;
import com.app.mvvm.repository.ICorCallback;
import com.app.mvvm.repository.MainRepository;

public class MainViewModel extends ViewModel {

    MutableLiveData<Integer> mProgress = new MutableLiveData<>();
    MutableLiveData<String> mCor = new MutableLiveData<>();
    MainRepository repository;
    int VISIVEL = 0;
    int INVISIVEL = 4;
    public MainViewModel() {
        mProgress.postValue(INVISIVEL);
        mCor.postValue("...");
        repository = new MainRepository();
    }

    public void sugerirCor(){
        // show progressBar
        mProgress.postValue(VISIVEL);

        repository.sugerirNovaCor(new ICorCallback() {
            @Override
            public void onCorSuggested(Cor drink) {
                //hide progressBar
                mProgress.postValue(INVISIVEL);
                // post Drink
                mCor.postValue(drink.getCor());
            }

            @Override
            public void onFailed() {
                Log.i("TAG ERRO", "Ocorreu um erro inesperado!");
            }
        });
    }
    public MutableLiveData<Integer> getProgress() {
        return mProgress;
    }

    public MutableLiveData<String> getCor() {
        return mCor;
    }
}
