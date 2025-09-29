package com.example.categoryapp.repository;
import com.example.categoryapp.entity.Category; import org.springframework.data.jpa.repository.*; import org.springframework.data.domain.*;
public interface CategoryRepository extends JpaRepository<Category,Long>{ Page<Category> findByNameContainingIgnoreCase(String name, Pageable pageable); }