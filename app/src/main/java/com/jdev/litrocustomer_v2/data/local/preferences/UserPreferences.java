package com.jdev.litrocustomer_v2.data.local.preferences;

import android.content.Context;
import android.content.SharedPreferences;

import com.jdev.litrocustomer_v2.domain.model.Customer;

public class UserPreferences {

    private static final String PREFS_NAME = "litro_customer_prefs";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_FIRST_NAME = "first_name";
    private static final String KEY_LAST_NAME = "last_name";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_MOBILE = "mobile";
    private static final String KEY_PHOTO_URL = "photo_url";

    private static final String KEY_FCM_TOKEN = "fcm_token";

    private final SharedPreferences sharedPreferences;

    public UserPreferences(Context context){
        this.sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public void saveCustomer(Customer customer){
        sharedPreferences.edit()
                .putString(KEY_USER_ID, customer.getUserId())
                .putString(KEY_FIRST_NAME, customer.getFirstName())
                .putString(KEY_LAST_NAME, customer.getLastName())
                .putString(KEY_EMAIL, customer.getEmail())
                .putString(KEY_EMAIL, customer.getEmail())
                .putString(KEY_MOBILE, customer.getMobile())
                .putString(KEY_PHOTO_URL, customer.getPhotoUrl())
                .apply();
    }

    public Customer getCustomer() {
        String userId = sharedPreferences.getString(KEY_USER_ID, null);
        if (userId == null) return null;


        return new Customer(
                userId,
                sharedPreferences.getString(KEY_FIRST_NAME, null),
                sharedPreferences.getString(KEY_LAST_NAME, null),
                sharedPreferences.getString(KEY_EMAIL, null),
                sharedPreferences.getString(KEY_MOBILE, null),
                sharedPreferences.getString(KEY_PHOTO_URL, null)
        );
    }

    public boolean isLoggedIn(){
        return sharedPreferences.getString(KEY_USER_ID,null) != null;
    }

    public void saveFcmToken(String token){
        sharedPreferences.edit().putString(KEY_FCM_TOKEN, token).apply();
    }

    public String getFcmToken(){
        return sharedPreferences.getString(KEY_FCM_TOKEN, null);
    }

    public void clearAll(){
        sharedPreferences.edit().clear().apply();
    }

}
