package com.examly.springapp.service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {
    @Autowired
    private GrievanceCategoryRepository categoryRepository;

    @Override
    public GrievanceCategory save(GrievanceCategory category) {
        return categoryRepository.save(category);
    }

    @Override
    public List<GrievanceCategory> findAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Optional<GrievanceCategory> findById(Long id) {
        return categoryRepository.findById(id);
    }

    @Override
    public GrievanceCategory update(Long id, GrievanceCategory category) {
        category.setId(id);
        return categoryRepository.save(category);
    }

    @Override
    public List<GrievanceCategory> search(String query) {
        return categoryRepository.findByNameContaining(query);
    }
}