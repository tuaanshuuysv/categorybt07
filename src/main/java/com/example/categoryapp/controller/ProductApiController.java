package com.example.categoryapp.controller;
import com.example.categoryapp.entity.*; import com.example.categoryapp.service.*; import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*; import org.springframework.http.ResponseEntity; import org.springframework.data.domain.*;
@RestController @RequestMapping("/api/products")
public class ProductApiController{
 private final ProductService ps; private final CategoryService cs;
 public ProductApiController(ProductService ps, CategoryService cs){this.ps=ps; this.cs=cs;}
 @GetMapping public Page<Product> list(@RequestParam(required=false) String keyword, @RequestParam(required=false) Long categoryId, @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size){ return ps.list(keyword, categoryId, PageRequest.of(page, size));}
 @GetMapping("/{id}") public ResponseEntity<Product> get(@PathVariable Long id){ return ps.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
 @PostMapping public ResponseEntity<?> create(@Valid @RequestBody Product p, @RequestParam(required=false) Long categoryId){
   if(categoryId!=null){ Category c = cs.findById(categoryId).orElse(null); if(c==null) return ResponseEntity.badRequest().body("Invalid categoryId"); p.setCategory(c); }
   return ResponseEntity.ok(ps.save(p));
 }
 @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody Product p, @RequestParam(required=false) Long categoryId){
   return ps.findById(id).map(ex -> { if(categoryId!=null){ Category c = cs.findById(categoryId).orElse(null); if(c==null) return ResponseEntity.badRequest().body("Invalid categoryId"); p.setCategory(c);} else { p.setCategory(ex.getCategory()); } p.setId(id); return ResponseEntity.ok(ps.save(p)); }).orElse(ResponseEntity.notFound().build());
 }
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ ps.deleteById(id); return ResponseEntity.noContent().build(); }
}