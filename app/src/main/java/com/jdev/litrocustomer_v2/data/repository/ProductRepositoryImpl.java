package com.jdev.litrocustomer_v2.data.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;

import com.jdev.litrocustomer_v2.core.utils.Resource;
import com.jdev.litrocustomer_v2.data.local.db.dao.ProductDao;
import com.jdev.litrocustomer_v2.data.local.db.entities.ProductEntity;
import com.jdev.litrocustomer_v2.data.local.db.mapper.ProductMapper;
import com.jdev.litrocustomer_v2.data.remote.api.LitroApiService;
import com.jdev.litrocustomer_v2.domain.model.Product;
import com.jdev.litrocustomer_v2.domain.repository.ProductRepository;

import java.util.List;
import java.util.concurrent.Executor;

public class ProductRepositoryImpl implements ProductRepository {

    private final ProductDao productDao;
    private final LitroApiService apiService;
    private final Executor executor;
    private static final long CACHE_TIMEOUT = 5 * 60 * 1000; // 5 minutes
    public ProductRepositoryImpl(ProductDao productDao, LitroApiService apiService, Executor executor) {
        this.productDao = productDao;
        this.apiService = apiService;
        this.executor = executor;
    }

    @Override
    public LiveData<Resource<List<Product>>> getProducts() {
        return new NetworkBoundResource<List<Product>, List<Product>>() {

            @Override
            protected LiveData<List<Product>> loadFromDb() {
                // Convert LiveData<List<ProductEntity>> to LiveData<List<Product>>
                LiveData<List<ProductEntity>> entities = productDao.getAllProducts();
                MediatorLiveData<List<Product>> result = new MediatorLiveData<>();

                result.addSource(entities, productEntities -> {
                    result.setValue(ProductMapper.toDomainList(productEntities));
                });

                return result;
            }

            @Override
            protected boolean shouldFetch(List<Product> data) {
                // Fetch if:
                // 1. No cached data
                // 2. Cache is stale (older than CACHE_TIMEOUT)
                if (data == null || data.isEmpty()) {
                    return true;
                }

                Long cacheTimestamp = productDao.getCacheTimestamp();
                if (cacheTimestamp == null) {
                    return true;
                }

                long currentTime = System.currentTimeMillis();
                return (currentTime - cacheTimestamp) > CACHE_TIMEOUT;
            }

            @Override
            protected void fetchFromNetwork(ResultCallback<List<Product>> callback) {
                executor.execute(() -> {
                    try {
                        List<Product> products = apiService.getProducts();
                        callback.onSuccess(products);
                    } catch (Exception e) {
                        callback.onError(e.getMessage());
                    }
                });
            }

            @Override
            protected void saveCallResult(List<Product> data) {
                executor.execute(() -> {
                    // Clear old cache
                    productDao.deleteAllProducts();
                    // Insert new data
                    productDao.insertProducts(ProductMapper.toEntityList(data));
                });
            }
        }.asLiveData();
    }

    @Override
    public LiveData<Resource<Product>> getProductById(String productId) {
        MediatorLiveData<Resource<Product>> result = new MediatorLiveData<>();
        result.setValue(Resource.loading());

        LiveData<ProductEntity> source = productDao.getProductById(productId);
        result.addSource(source, entity -> {
            if (entity != null) {
                result.setValue(Resource.success(ProductMapper.toDomain(entity)));
            } else {
                result.setValue(Resource.error("Product not found"));
            }
        });

        return result;
    }

    @Override
    public void refreshProducts() {
        executor.execute(() -> {
            try {
                List<Product> products = apiService.getProducts();
                productDao.deleteAllProducts();
                productDao.insertProducts(ProductMapper.toEntityList(products));
            } catch (Exception e) {
                // Handle error (could emit to LiveData)
            }
        });
    }
}
