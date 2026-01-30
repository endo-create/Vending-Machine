package com.Lanza.Vending.Machine.controller;

import com.Lanza.Vending.Machine.model.Product;
import com.Lanza.Vending.Machine.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/PostProduct")
    public Product saveProduct (Product product) {
        return productService.saveProduct(product);
    }

    @GetMapping("/GetAllProduct")
    public List<Product> getAllProduct () {
        return productService.getAllProducts();
    }

    @GetMapping("/GetProduct:{id}")
    public Product getProduct (@PathVariable Long id) {
        return productService.getProduct(id);
    }

    @DeleteMapping("/DeleteProduct")
    public String deleteProduct (@PathVariable Long id) {
        productService.deleteProduct(id);
        return "Prodotto con ID: " + id + " eliminato";
    }
}
