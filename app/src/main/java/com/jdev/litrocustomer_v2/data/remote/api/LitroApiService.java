package com.jdev.litrocustomer_v2.data.remote.api;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.jdev.litrocustomer_v2.domain.model.Product;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class LitroApiService {

    private static final String BASE_URL = "YOUR_URL";
    private final OkHttpClient okHttpClient;
    private final Gson gson;

    public LitroApiService(OkHttpClient okHttpClient, Gson gson) {
        this.okHttpClient = okHttpClient;
        this.gson = gson;
    }

    public List<Product> getProducts() throws IOException {

        Request request = new Request.Builder()
                .url(BASE_URL + "/getProductInfo")
                .get()
                .build();

        try (Response response = okHttpClient.newCall(request).execute()) {
            if (response.isSuccessful() && response.body() != null) {
                String json = response.body().toString();
                Type listType = new TypeToken<List<Product>>() {
                }.getType();
                return gson.fromJson(json, listType);
            } else {
                throw new IOException("Failed to Fetch products:" + response.code());
            }
        }

    }
}
