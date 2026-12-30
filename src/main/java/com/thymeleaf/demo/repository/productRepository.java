package com.thymeleaf.demo.repository;

import com.thymeleaf.demo.entity.product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface productRepository extends JpaRepository<product, Long> {

}
