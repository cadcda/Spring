package com.example.JOB.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.JOB.Model.Product;
import com.example.JOB.Service.ProdService;

@RestController
public class ProdController {
	
	@Autowired
	private ProdService service;
	
	@GetMapping("/getproduct")
	public List<Product> getProducts() {
		return service.getProducts();
	}
	
	@GetMapping("/product/{prodid}")
	public Product getproduct(@PathVariable int prodid) {
		return service.getProduct(prodid);
	}
	
	@PostMapping("/addproduct")
	public Product add(@RequestBody Product prod) {
		return service.add(prod);
		
	}
	
	@PutMapping("/update")
	public Product update(@RequestBody Product prod) {
		return service.update(prod);
	}
	
	@DeleteMapping("/delete/{prodid}")
	public void delete(@PathVariable int prodid) {
		service.delete(prodid);
	}
	
}
