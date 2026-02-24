package com.aplication.CategoryProduct.controller;
import com.aplication.CategoryProduct.entity.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;
import com.aplication.CategoryProduct.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired
    public CategoryService categoryService;
    @PostMapping
   public Category createCategory(@RequestBody Category category){
    return categoryService.addCategory(category);
   }
   @GetMapping("/count")
   public Long getCategoryCount(){
    return categoryService.getCategoriesCount();
   }
   @GetMapping("/{id}")
   public Category getCategoryById(@PathVariable long id){
    return categoryService.getCategoryById(id);
   }
    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable Long id){
        categoryService.deleteCategory(id);
    }
    @PutMapping("/{id}")
    public Category updateById(@PathVariable Long id, @RequestBody Category category){
        return categoryService.updateById(id, category);
    }
     @GetMapping("/filter")
    public List<Category> findByCredit(@RequestParam Integer credit){
        return categoryService.getCategoryByCredit(credit);
    }
}
