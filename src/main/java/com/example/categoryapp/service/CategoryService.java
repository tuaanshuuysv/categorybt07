package com.example.categoryapp.service;
import com.example.categoryapp.entity.Category; import org.springframework.data.domain.*; import java.util.*;
public interface CategoryService{ Page<Category> list(String keyword, Pageable pageable); Optional<Category> findById(Long id); Category save(Category c); void deleteById(Long id);}