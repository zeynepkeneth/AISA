package com.sha.spring_boot_device_seller.repository;

import com.sha.spring_boot_device_seller.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

//Aotomaticly hadles CRUD operaiton:
public interface ProductRepository extends JpaRepository<Product, Long> {

}
