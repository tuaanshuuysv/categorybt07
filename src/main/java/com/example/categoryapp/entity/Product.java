package com.example.categoryapp.entity;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.math.BigDecimal; import java.time.LocalDateTime;
@Entity @Table(name="products")
public class Product{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Column(nullable=false,length=200) private String title;
 @NotNull @Min(0) private Integer quantity=0;
 @Column(length=1000) private String description;
 @NotNull @DecimalMin(value="0.0",inclusive=true) @Column(precision=12,scale=2,nullable=false) private BigDecimal price=BigDecimal.ZERO;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="category_id") private Category category;
 @Column(nullable=false,updatable=false) private LocalDateTime createdAt;
 @PrePersist public void pre(){this.createdAt=LocalDateTime.now();}
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getTitle(){return title;} public void setTitle(String t){this.title=t;}
 public Integer getQuantity(){return quantity;} public void setQuantity(Integer q){this.quantity=q;}
 public String getDescription(){return description;} public void setDescription(String d){this.description=d;}
 public java.math.BigDecimal getPrice(){return price;} public void setPrice(java.math.BigDecimal p){this.price=p;}
 public Category getCategory(){return category;} public void setCategory(Category c){this.category=c;}
 public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime c){this.createdAt=c;}
}