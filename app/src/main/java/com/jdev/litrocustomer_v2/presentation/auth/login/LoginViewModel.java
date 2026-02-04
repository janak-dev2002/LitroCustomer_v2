package com.jdev.litrocustomer_v2.presentation.auth.login;

import android.content.Intent;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.jdev.litrocustomer_v2.core.base.BaseViewModel;
import com.jdev.litrocustomer_v2.domain.model.Customer;
import com.jdev.litrocustomer_v2.domain.repository.AuthRepository;

public class LoginViewModel extends BaseViewModel {

    private final AuthRepository authRepository;

    private final MutableLiveData<LoginUiState> _uiState = new MutableLiveData<>();
    public LiveData<LoginUiState> uiState = _uiState;

    public LoginViewModel(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public void checkAutoLogin() {
        if (authRepository.isLoggedIn()) {
            Customer localCustomer = authRepository.getLocalCustomer();
            _uiState.setValue(LoginUiState.success(localCustomer));
        }
    }

    // * Handle Google Sign-In result from Activity
    public void handleGoogleSignInResult(Intent data) {

        Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
        try {
            GoogleSignInAccount account = task.getResult(ApiException.class);
            if (account != null && account.getIdToken() != null) {
                signInWithGoogle(account.getIdToken());
            } else {
                _uiState.setValue(LoginUiState.error("Failed to get Google account"));
            }
        } catch (ApiException e) {
            _uiState.setValue(LoginUiState.error("Google Sign-In failed: " + e.getStatusCode()));
        }
    }

    // * Sign in with Google ID Token via Firebase
    private void signInWithGoogle(String idToken) {


        _uiState.setValue(LoginUiState.loading());

        authRepository.signInWithGoogle(idToken).observeForever(resource -> {
            switch (resource.getStatus()) {
                case LOADING:
                    // Already set above
                    break;
                case SUCCESS:
                    _uiState.setValue(LoginUiState.success(resource.getData()));
                    break;
                case ERROR:
                    _uiState.setValue(LoginUiState.error(resource.getMessage()));
                    break;
            }
        });
    }
}
