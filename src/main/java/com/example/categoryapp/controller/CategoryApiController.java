package com.example.categoryapp.controller;
import com.example.categoryapp.entity.Category; import com.example.categoryapp.service.CategoryService;
import jakarta.validation.Valid; import org.springframework.web.bind.annotation.*; import org.springframework.http.ResponseEntity; import org.springframework.data.domain.*;
@RestController @RequestMapping("/api/categories")
public class CategoryApiController{
 private final CategoryService svc; public CategoryApiController(CategoryService s){this.svc=s;}
 @GetMapping public Page<Category> list(@RequestParam(required=false) String keyword, @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size){ return svc.list(keyword, PageRequest.of(page, size)); }
 @GetMapping("/{id}") public ResponseEntity<Category> get(@PathVariable Long id){ return svc.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
 @PostMapping public ResponseEntity<Category> create(@Valid @RequestBody Category c){ return ResponseEntity.ok(svc.save(c)); }
 @PutMapping("/{id}") public ResponseEntity<Category> update(@PathVariable Long id, @Valid @RequestBody Category c){ return svc.findById(id).map(x->{ c.setId(id); return ResponseEntity.ok(svc.save(c)); }).orElse(ResponseEntity.notFound().build()); }
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ svc.deleteById(id); return ResponseEntity.noContent().build(); }
}