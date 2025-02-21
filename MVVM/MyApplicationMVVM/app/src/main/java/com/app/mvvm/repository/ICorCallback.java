package com.app.mvvm.repository;

import com.app.mvvm.model.Cor;

public interface ICorCallback {
    void onCorSuggested(Cor drink);
    void onFailed();
}
