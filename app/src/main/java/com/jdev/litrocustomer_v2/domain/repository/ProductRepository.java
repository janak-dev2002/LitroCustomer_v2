package com.jdev.litrocustomer_v2.domain.repository;

import androidx.lifecycle.LiveData;
import com.jdev.litrocustomer_v2.core.utils.Resource;
import com.jdev.litrocustomer_v2.domain.model.Product;
import java.util.List;

public interface ProductRepository {

    LiveData<Resource<List<Product>>> getProducts();

    LiveData<Resource<Product>> getProductById(String productId);

    void refreshProducts();
}