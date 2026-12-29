package org.yearup.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories()
    {

        // get all categories
        return this.categoryRepository.findAll();
    }

    public Category getById(int categoryId)
    {
        // get category by id
        return this.categoryRepository.findById(categoryId).orElse(null);
    }

    public Category create(Category category)
    {
        // create a new category
        return this.categoryRepository.save(category);
    }

    public Category update(int categoryId, Category newCategory) {
        // update category and return the updated category
        Category oldCategory = this.categoryRepository.findById(categoryId).orElse(null);
        if (oldCategory == null) {
            throw new EntityNotFoundException();
        }

        oldCategory.setName(newCategory.getName());
        oldCategory.setDescription(newCategory.getDescription());
        
        return this.categoryRepository.save(oldCategory);

    }

    public void delete(int categoryId)
    {
        // delete category

        Category category = this.categoryRepository.findById(categoryId).orElse(null);

        if(category == null){
            throw new EntityNotFoundException();
        }

        this.categoryRepository.deleteById(categoryId);
    }
    }


