package com.jdev.litrocustomer_v2.data.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;
import com.jdev.litrocustomer_v2.core.utils.Resource;
import com.jdev.litrocustomer_v2.data.local.preferences.UserPreferences;
import com.jdev.litrocustomer_v2.domain.model.Customer;
import com.jdev.litrocustomer_v2.domain.repository.AuthRepository;

public class AuthRepositoryImpl implements AuthRepository {

    private final FirebaseAuth firebaseAuth;
    private final UserPreferences userPreferences;


    public AuthRepositoryImpl(FirebaseAuth firebaseAuth, UserPreferences userPreferences) {

        this.firebaseAuth = firebaseAuth;
        this.userPreferences = userPreferences;
    }


    @Override
    public LiveData<Resource<Customer>> signInWithGoogle(String idToken) {

        MutableLiveData<Resource<Customer>> result = new MutableLiveData<>();
        result.setValue(Resource.loading());

        // Create Firebase credential from Google ID Token
        AuthCredential credential = GoogleAuthProvider.getCredential(idToken, null);

        //Sign In with Firebase
        firebaseAuth.signInWithCredential(credential)
                .addOnSuccessListener(authResult -> {
                    FirebaseUser firebaseUser = authResult.getUser();

                    if (firebaseUser != null) {
                        Customer customer = convertFirebaseUserToCustomer(firebaseUser);
                        // Save customer to local preferences
                        userPreferences.saveCustomer(customer);
                        result.setValue(Resource.success(customer));
                    } else {
                        result.setValue(Resource.error("Failed to get user data"));
                    }
                })
                .addOnFailureListener(e ->
                    result.setValue(Resource.error("Sign-in failed: " + e.getMessage()))
                );

        return result;
    }


    private Customer convertFirebaseUserToCustomer(FirebaseUser firebaseUser) {

        String displayName = firebaseUser.getDisplayName();
        String firstName = "";
        String lastName = "";

        if (displayName != null && !displayName.isEmpty()) {
            String[] split = displayName.split(" ", 2);
            firstName = split[0];
            lastName = split.length > 1 ? split[1] : "";
        }

        return new Customer(
                firebaseUser.getUid(),
                firstName,
                lastName,
                firebaseUser.getEmail() != null ? firebaseUser.getEmail():"",
                firebaseUser.getPhoneNumber() != null ? firebaseUser.getPhoneNumber():"",
                firebaseUser.getPhotoUrl() != null ? firebaseUser.getPhotoUrl().toString() : ""
        );

    }

    @Override
    public Customer getLocalCustomer() {
        return userPreferences.getCustomer();
    }

    @Override
    public boolean isLoggedIn() {
        return userPreferences.isLoggedIn();
    }

    @Override
    public void logout() {
        firebaseAuth.signOut();
        userPreferences.clearAll();
    }
}
