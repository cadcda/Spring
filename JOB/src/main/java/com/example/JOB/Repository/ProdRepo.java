package com.example.JOB.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.JOB.Model.Product;

@Repository
public interface ProdRepo extends JpaRepository<Product,Integer> {

}
