package com.jdev.litrocustomer_v2.presentation.auth.login;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.firebase.auth.FirebaseAuth;
import com.jdev.litrocustomer_v2.R;
import com.jdev.litrocustomer_v2.data.local.preferences.UserPreferences;
import com.jdev.litrocustomer_v2.data.repository.AuthRepositoryImpl;
import com.jdev.litrocustomer_v2.databinding.ActivityLoginBinding;
import com.jdev.litrocustomer_v2.domain.repository.AuthRepository;
// Import your MainActivity or HomeActivity here
// import com.jdev.litrocustomer_v2.presentation.main.MainActivity;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;
    private LoginViewModel viewModel;
    private GoogleSignInClient googleSignInClient;

    // Modern approach: ActivityResultLauncher instead of startActivityForResult
    private final ActivityResultLauncher<Intent> googleSignInLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getData() != null) {
                    viewModel.handleGoogleSignInResult(result.getData());
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupGoogleSignIn();
        setupViewModel();
        setupClickListeners();
        observeUiState();

        // Check auto-login
        viewModel.checkAutoLogin();
    }

    private void setupGoogleSignIn() {
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(getString(R.string.default_web_client_id))
                .requestEmail()
                .requestProfile()
                .build();

        googleSignInClient = GoogleSignIn.getClient(this, gso);
    }

    private void setupViewModel() {
        // Manual Dependency Injection
        UserPreferences userPreferences = new UserPreferences(this);
        AuthRepository authRepository = new AuthRepositoryImpl(
                FirebaseAuth.getInstance(),
                userPreferences
        );

        LoginViewModelFactory factory = new LoginViewModelFactory(authRepository);
        viewModel = new ViewModelProvider(this, factory).get(LoginViewModel.class);
    }

    private void setupClickListeners() {
        binding.btnGoogleSignIn.setOnClickListener(v -> {
            // Sign out first to force account picker
            googleSignInClient.signOut().addOnCompleteListener(task -> {
                Intent signInIntent = googleSignInClient.getSignInIntent();
                googleSignInLauncher.launch(signInIntent);
            });
        });
    }

    private void observeUiState() {

        viewModel.uiState.observe(this, state -> {
            // Handle loading state
            binding.progressBar.setVisibility(state.isLoading() ? View.VISIBLE : View.GONE);
            binding.btnGoogleSignIn.setEnabled(!state.isLoading());

            // Handle success state
            if (state.isLoggedIn()) {
                navigateToHome();
            }

            // Handle error state
            if (state.getErrorMessage() != null) {
                Toast.makeText(this, state.getErrorMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void navigateToHome() {
        // Replace with your MainActivity or HomeActivity
        // Intent intent = new Intent(this, MainActivity.class);
        // startActivity(intent);
        // finish();

        Toast.makeText(this, "Login Successful! Navigate to Home.", Toast.LENGTH_SHORT).show();
    }
}