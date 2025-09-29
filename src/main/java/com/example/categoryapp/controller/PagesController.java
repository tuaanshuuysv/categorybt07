package com.example.categoryapp.controller;
import org.springframework.stereotype.Controller; import org.springframework.web.bind.annotation.GetMapping;
@Controller public class PagesController{
 @GetMapping("/") public String home(){ return "redirect:/ajax/products"; }
 @GetMapping("/ajax/categories") public String ajaxCat(){ return "ajax/categories"; }
 @GetMapping("/ajax/products") public String ajaxProd(){ return "ajax/products"; }
}