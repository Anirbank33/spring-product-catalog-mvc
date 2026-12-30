package com.thymeleaf.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.thymeleaf.demo.entity.product;
import com.thymeleaf.demo.repository.productRepository;

@Controller
@RequestMapping("/product")
public class productController {
    private final productRepository productRepo;

    public productController(productRepository productRepo) {
        this.productRepo = productRepo;
    }

    @GetMapping
    public String showProducts(Model model) {
        model.addAttribute("products", productRepo.findAll());
        return "product/product";
    }

    @PostMapping
    public String createProduct(
            @RequestParam String name,
            @RequestParam Double price,
            Model model) {
        product newProduct = new product();
        newProduct.setName(name);
        newProduct.setPrice(price);
        productRepo.save(newProduct);
        return "redirect:/product";
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        System.out.println(id);
        productRepo.deleteById(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateProduct(
            @PathVariable Long id,
            @RequestParam String name,
            @RequestParam Double price) {

        return productRepo.findById(id)
                .map(existingProduct -> {
                    existingProduct.setName(name);
                    existingProduct.setPrice(price);
                    productRepo.save(existingProduct);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
