package com.example.categoryapp.service.impl;
import com.example.categoryapp.entity.Product; import com.example.categoryapp.repository.ProductRepository; import com.example.categoryapp.service.ProductService;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import org.springframework.data.domain.*; import java.util.*;
@Service @Transactional public class ProductServiceImpl implements ProductService{
 private final ProductRepository repo; public ProductServiceImpl(ProductRepository r){this.repo=r;}
 public Page<Product> list(String keyword, Long categoryId, Pageable pageable){ 
  if ((keyword == null || keyword.isBlank()) && categoryId == null) { return repo.findAll(pageable); }
  return repo.search((keyword == null || keyword.isBlank()) ? null : keyword.trim(), categoryId, pageable);
 }
 public Optional<Product> findById(Long id){return repo.findById(id);} public Product save(Product p){return repo.save(p);} public void deleteById(Long id){repo.deleteById(id);} }