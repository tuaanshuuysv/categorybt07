package com.example.categoryapp.entity;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.time.LocalDateTime;
@Entity @Table(name="categories")
public class Category{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Column(nullable=false,unique=true,length=150) private String name;
 @Column(length=500) private String description;
 @Column(nullable=false) private Boolean active=true;
 @Column(nullable=false,updatable=false) private LocalDateTime createdAt;
 @PrePersist public void pre(){this.createdAt=LocalDateTime.now();}
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getName(){return name;} public void setName(String n){this.name=n;}
 public String getDescription(){return description;} public void setDescription(String d){this.description=d;}
 public Boolean getActive(){return active;} public void setActive(Boolean a){this.active=a;}
 public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime c){this.createdAt=c;}
}