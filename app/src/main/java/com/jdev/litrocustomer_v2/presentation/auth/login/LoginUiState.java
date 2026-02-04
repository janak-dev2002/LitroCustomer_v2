package com.jdev.litrocustomer_v2.presentation.auth.login;

import com.jdev.litrocustomer_v2.domain.model.Customer;

/**
 * Represents all possible states of the Login screen
 */
public class LoginUiState {

    private final boolean isLoading;
    private final boolean isLoggedIn;
    private final Customer customer;
    private final String errorMessage;

    private LoginUiState(boolean isLoading, boolean isLoggedIn,
                         Customer customer, String errorMessage) {
        this.isLoading = isLoading;
        this.isLoggedIn = isLoggedIn;
        this.customer = customer;
        this.errorMessage = errorMessage;
    }

    // ========== Factory Methods ==========

    public static LoginUiState initial() {
        return new LoginUiState(false, false, null, null);
    }

    public static LoginUiState loading() {
        return new LoginUiState(true, false, null, null);
    }

    public static LoginUiState success(Customer customer) {
        return new LoginUiState(false, true, customer, null);
    }

    public static LoginUiState error(String message) {
        return new LoginUiState(false, false, null, message);
    }

    // ========== Getters ==========

    public boolean isLoading() {
        return isLoading;
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}