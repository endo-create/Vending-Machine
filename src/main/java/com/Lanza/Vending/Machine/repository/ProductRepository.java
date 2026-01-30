package com.Lanza.Vending.Machine.repository;

import com.Lanza.Vending.Machine.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
