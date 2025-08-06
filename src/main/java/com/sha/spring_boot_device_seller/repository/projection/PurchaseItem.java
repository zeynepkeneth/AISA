package com.sha.spring_boot_device_seller.repository.projection;

import com.sha.spring_boot_device_seller.model.ProductType;

import java.time.LocalDateTime;

public interface PurchaseItem {
    String getName();
    ProductType getType();
    Double getPrice();
    String getColor();
    LocalDateTime getPurchaseTime();

}
