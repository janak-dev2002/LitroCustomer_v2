package com.jdev.litrocustomer_v2.core.base;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public abstract class BaseViewModel extends ViewModel {

    // Private mutable LiveData (only this class can modify)
    protected final MutableLiveData<Boolean> _isLoading = new MutableLiveData<>(false); // this object is responsible for updating loading state
    // Public read-only LiveData (UI can only observe, not modify)
    public final LiveData<Boolean> isLoading = _isLoading; // this object is responsible for exposing loading state to the UI, this cant be modified outside this class (Read Only)

    protected final MutableLiveData<String> _errorMessage = new MutableLiveData<>();
    public final LiveData<String> errorMessage = _errorMessage;


    protected void setLoading(boolean loading) {
        _isLoading.postValue(loading);
    }


    protected void setError(String message) {
        _errorMessage.postValue(message);
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        // Cleanup resources if needed
        // Since we're using LiveData (not RxJava), no manual cleanup needed
    }
}