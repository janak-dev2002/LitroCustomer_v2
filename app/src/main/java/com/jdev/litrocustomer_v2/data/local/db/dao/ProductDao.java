package com.jdev.litrocustomer_v2.data.local.db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.jdev.litrocustomer_v2.data.local.db.entities.ProductEntity;

import java.util.List;

@Dao
public interface ProductDao {

//     Get all products (LiveData auto-updates UI)
    @Query("SELECT * FROM products ORDER BY item_name ASC")
    LiveData<List<ProductEntity>> getAllProducts();

    @Query("SELECT * FROM products WHERE item_id = :productId LIMIT 1")
    LiveData<ProductEntity> getProductById(String productId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertProducts(List<ProductEntity> products);

    @Query("DELETE FROM products")
    void deleteAllProducts();

    @Query("SELECT COUNT(*) FROM products")
    int getProductCount();

    @Query("SELECT cached_at FROM products LIMIT 1")
    Long getCacheTimestamp();
}
