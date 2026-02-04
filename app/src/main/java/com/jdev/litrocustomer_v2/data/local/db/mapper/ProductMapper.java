package com.jdev.litrocustomer_v2.data.local.db.mapper;

import com.jdev.litrocustomer_v2.data.local.db.entities.ProductEntity;
import com.jdev.litrocustomer_v2.domain.model.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductMapper {

    public static Product toDomain(ProductEntity productEntity) {

        if (productEntity == null) return null;

        return new Product(
                productEntity.getItemId(),
                productEntity.getItemCode(),
                productEntity.getItemCode(),
                productEntity.getItemPrice(),
                productEntity.getItemImage(),
                productEntity.getItemDescription()
        );
    }

    public static ProductEntity toEntity(Product product) {

        if (product == null) return null;

        return new ProductEntity(
                product.getItemId(),
                product.getItemCode(),
                product.getItemName(),
                product.getItemPrice(),
                product.getItemImage(),
                product.getItemDescription(),
                System.currentTimeMillis()
        );
    }


    public static List<Product> toDomainList(List<ProductEntity> productEntities) {

        List<Product> products = new ArrayList<>();
        if (productEntities != null) {
            for (ProductEntity productEntity : productEntities) {
                products.add(toDomain(productEntity));
            }
        }
        return products;
    }

    public static List<ProductEntity> toEntityList(List<Product> products) {

        List<ProductEntity> productEntities = new ArrayList<>();

        if (products != null) {
            for (Product product : products) {
                productEntities.add(toEntity(product));
            }
        }

        return productEntities;
    }

}
