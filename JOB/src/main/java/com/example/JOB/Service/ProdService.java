package com.example.JOB.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.JOB.Model.Product;
import com.example.JOB.Repository.ProdRepo;

@Service
public class ProdService {
	
	@Autowired
	private ProdRepo repo;
	
	public List<Product> getProducts() {
		return  repo.findAll();
	}
	
	
	public Product getProduct(int prodid) {
		return repo.findById(prodid).orElse(null);
	}
	
	public Product add(Product prod) {
		return repo.save(prod);
	}
	
	public Product update(Product prod) {
		return repo.save(prod);
	}
	
	public void delete(int prodid) {
		repo.deleteById(prodid);
	}
	
	

}
