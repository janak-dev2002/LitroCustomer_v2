package com.jdev.litrocustomer_v2.data.local.db.entities;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "products")
public class ProductEntity {


    @PrimaryKey
    @ColumnInfo(name = "item_id")
    private String itemId;

    @ColumnInfo(name = "item_code")
    private String itemCode;

    @ColumnInfo(name = "item_name")
    private String itemName;

    @ColumnInfo(name = "item_price")
    private double itemPrice;

    @ColumnInfo(name = "item_image")
    private String itemImage;

    @ColumnInfo(name = "item_description")
    private String itemDescription;

    @ColumnInfo(name = "cached_at")
    private long cachedAt;  // Timestamp for cache invalidation


    // Constructor
    public ProductEntity(String itemId, String itemCode, String itemName,
                         double itemPrice, String itemImage, String itemDescription,
                         long cachedAt) {
        this.itemId = itemId;
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        this.itemImage = itemImage;
        this.itemDescription = itemDescription;
        this.cachedAt = cachedAt;
    }


    // Getters and Setters
    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(double itemPrice) {
        this.itemPrice = itemPrice;
    }

    public String getItemImage() {
        return itemImage;
    }

    public void setItemImage(String itemImage) {
        this.itemImage = itemImage;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    public long getCachedAt() {
        return cachedAt;
    }

    public void setCachedAt(long cachedAt) {
        this.cachedAt = cachedAt;
    }

}
