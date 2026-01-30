package com.Lanza.Vending.Machine.service;

import com.Lanza.Vending.Machine.exception.ResourceNotFoundException;
import com.Lanza.Vending.Machine.model.Product;
import com.Lanza.Vending.Machine.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepository productRepository;

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public void deleteProduct (Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Prodotto con ID: " + id + " non trovato"));
        product.setStatus(false);
        productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProduct (Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Prodotto con ID: " + id + " non trovato"));
    }
}
