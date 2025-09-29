package com.example.categoryapp.service;
import com.example.categoryapp.entity.Product; import org.springframework.data.domain.*; import java.util.*;
public interface ProductService{ Page<Product> list(String keyword, Long categoryId, Pageable pageable); Optional<Product> findById(Long id); Product save(Product p); void deleteById(Long id);}