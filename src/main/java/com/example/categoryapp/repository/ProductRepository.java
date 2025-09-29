package com.example.categoryapp.repository;
import com.example.categoryapp.entity.Product; import org.springframework.data.jpa.repository.*; import org.springframework.data.domain.*; import org.springframework.data.repository.query.Param; import org.springframework.data.jpa.repository.Query;
public interface ProductRepository extends JpaRepository<Product,Long>{
 Page<Product> findByTitleContainingIgnoreCase(String title, Pageable pageable);
 @Query("select p from Product p where (:keyword is null or lower(p.title) like lower(concat('%',:keyword,'%'))) and (:categoryId is null or p.category.id=:categoryId)")
 Page<Product> search(@Param("keyword") String keyword, @Param("categoryId") Long categoryId, Pageable pageable);
}