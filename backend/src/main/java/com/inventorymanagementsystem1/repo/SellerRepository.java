package com.inventorymanagementsystem1.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventorymanagementsystem1.model.Seller;

public interface SellerRepository extends JpaRepository <Seller,Long> {

}
