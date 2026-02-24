package com.aplication.CategoryProduct.service;
import com.aplication.CategoryProduct.entity.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.aplication.CategoryProduct.repository.CategoryRepository;
import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public Category addCategory(Category category){
        return categoryRepository.save(category);
    }

    public Category getCategoryById(Long categoryId){
        Category categoryById = categoryRepository.findById(categoryId).orElseThrow(()-> new RuntimeException("Category not found"));
        return categoryById;
    }
    public Long getCategoriesCount() {
        return categoryRepository.count();
    }
    
    public Category updateById(Long id, Category category){
        Category existingCategory = categoryRepository.findById(id).orElseThrow(()-> new RuntimeException("Category not found"));
        existingCategory.setName(category.getName());
        existingCategory.setDescription(category.getDescription());
        return categoryRepository.save(existingCategory);
    }
    public void deleteCategory(Long id){
        Category category = categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Category with +" +id+"not present"));
        categoryRepository.deleteById(id);
    }
    public List<Category> getCategoryByCredit(Integer credit){
        return categoryRepository.findByCredit(credit);
    }

}
