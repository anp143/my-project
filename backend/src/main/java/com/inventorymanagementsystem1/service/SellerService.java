package com.inventorymanagementsystem1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventorymanagementsystem1.model.Seller;
import com.inventorymanagementsystem1.repo.SellerRepository;


@Service
public class SellerService {

	@Autowired
	private SellerRepository repo;
	
	public Seller addSeller(Seller s) {
		return repo.save(s);
	}
	
	public List<Seller> getAllSellers(){
		return repo.findAll();
	}
	 public Seller updateSeller(Long id, Seller newSeller) {
		 Seller s= repo.findById(id).orElseThrow(()-> new RuntimeException("Seller not Found"));
		 s.setName(newSeller.getName());
		 s.setPhone(newSeller.getPhone());
		 s.setAddress(newSeller.getAddress());
		 return repo.save(s);
	 }
	 
	 public void deleteSeller(Long id) {
		 repo.deleteById(id);
	 }
}
