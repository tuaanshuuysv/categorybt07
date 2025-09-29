package com.example.categoryapp.service.impl;
import com.example.categoryapp.entity.Category; import com.example.categoryapp.repository.CategoryRepository; import com.example.categoryapp.service.CategoryService;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import org.springframework.data.domain.*;
import java.util.*;
@Service @Transactional public class CategoryServiceImpl implements CategoryService{
 private final CategoryRepository repo; public CategoryServiceImpl(CategoryRepository r){this.repo=r;}
 public Page<Category> list(String keyword, Pageable pageable){ return (keyword==null||keyword.trim().isEmpty()) ? repo.findAll(pageable) : repo.findByNameContainingIgnoreCase(keyword.trim(), pageable);}
 public Optional<Category> findById(Long id){return repo.findById(id);} public Category save(Category c){return repo.save(c);} public void deleteById(Long id){repo.deleteById(id);} }