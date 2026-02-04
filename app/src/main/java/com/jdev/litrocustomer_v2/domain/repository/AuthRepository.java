package com.jdev.litrocustomer_v2.domain.repository;

import androidx.lifecycle.LiveData;
import com.jdev.litrocustomer_v2.core.utils.Resource;
import com.jdev.litrocustomer_v2.domain.model.Customer;

public interface AuthRepository {


    LiveData<Resource<Customer>> signInWithGoogle(String idToken);

    Customer getLocalCustomer();

    boolean isLoggedIn();

    void logout();
}