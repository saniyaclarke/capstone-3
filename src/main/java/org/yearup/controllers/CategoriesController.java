package org.yearup.controllers;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Category;
import org.yearup.models.Product;
import org.yearup.service.CategoryService;
import org.yearup.service.ProductService;

import java.util.List;

// add the annotations to make this a REST controller
// add the annotation to make this controller the endpoint for the following url
// http://localhost:80 80/categories
// add annotation to allow cross site origin requests
@RequestMapping("/categories")
@CrossOrigin
@RestController
public class CategoriesController {
    private final CategoryService categoryService;
    private final ProductService productService;


    // create an Autowired constructor to inject the categoryService and productService

    @Autowired
    public CategoriesController(CategoryService categoryService, ProductService productService) {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    // add the appropriate annotation for a get action
    @GetMapping
    @PreAuthorize("permitAll()")
    public List<Category> getAll() {


        // find and return all categories
        return categoryService.getAllCategories();
    }

    // add the appropriate annotation for a get action
    @GetMapping("/{categoryId}")
    @PreAuthorize("permitAll()")
    public ResponseEntity<Category> getById(@PathVariable int categoryId) {
        // get the category by id
        Category category = this.categoryService.getById(categoryId);
        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } else {
            return ResponseEntity.status(HttpStatus.OK).body(category);

        }
    }

    // the url to return all products in category 1 would look like this
    // https://localhost:8080/categories/1/products
    @GetMapping("/{categoryId}/products")
    @PreAuthorize("permitAll()")
    public ResponseEntity<List<Product>> getProductsById(@PathVariable int categoryId) {
        // get a list of product by categoryId
        Category category = this.categoryService.getById(categoryId);
        if (category == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        List<Product> products = this.productService.listByCategoryId(categoryId);
        return ResponseEntity.status(HttpStatus.OK).body(products);

    }

    // add annotation to call this method for a POST action
    // add annotation to ensure that only an ADMIN can call this function
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<?> addCategory(@RequestBody Category category) {
        // insert the category and return it with status 201 Created
        if (category.getCategoryId() != 0) {//used 0 because getCategory is an int not Integer, want the id to be zero when adding so thats why we check for when it isn't for the exception
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        if (category.getName() == null || category.getName().isBlank()){
            return ResponseEntity.badRequest().body("You can't create a category with a blank name");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(this.categoryService.create(category));
    }

    // add annotation to call this method for a PUT (update) action - the url path must include the categoryId
    // add annotation to ensure that only an ADMIN can call this function
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{categoryId}")
    public ResponseEntity<?> updateCategory(@PathVariable int categoryId, @RequestBody Category newCategory) {
        // update the category by id and return the updated category (200 OK)
        if (newCategory.getCategoryId() != 0 && newCategory.getCategoryId() != categoryId) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        if (newCategory.getName() == null || newCategory.getName().isBlank()) {
            return ResponseEntity.badRequest().body("You can't update a category with and leave the name blank");
        }
        Category savedCategory = null;

        try {
            savedCategory = this.categoryService.update(categoryId, newCategory);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.OK).body(savedCategory);

    }


    // add annotation to call this method for a DELETE action - the url path must include the categoryId
    // add annotation to ensure that only an ADMIN can call this function
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{categoryId}")
    public ResponseEntity<Void> deleteCategory(@PathVariable int categoryId) {
        // delete the category by id and return status 204 No Content
        try {

            this.categoryService.delete(categoryId);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        //return ResponseEntity.noContent().build();
    }

}


