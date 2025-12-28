package com.examly.springapp.controller;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.service.GrievanceCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {
    @Autowired
    private GrievanceCategoryService categoryService;

    @PostMapping
    public ResponseEntity<GrievanceCategory> createCategory(@RequestBody GrievanceCategory category) {
        GrievanceCategory savedCategory = categoryService.save(category);
        return new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAllCategories() {
        List<GrievanceCategory> categories = categoryService.findAll();
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getCategoryById(@PathVariable Long id) {
        Optional<GrievanceCategory> category = categoryService.findById(id);
        return category.map(c -> new ResponseEntity<>(c, HttpStatus.OK))
                      .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> updateCategory(@PathVariable Long id, @RequestBody GrievanceCategory category) {
        GrievanceCategory updatedCategory = categoryService.update(id, category);
        return new ResponseEntity<>(updatedCategory, HttpStatus.OK);
    }

    @GetMapping("/search/{query}")
    public ResponseEntity<List<GrievanceCategory>> searchCategories(@PathVariable String query) {
        List<GrievanceCategory> categories = categoryService.search(query);
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }
}