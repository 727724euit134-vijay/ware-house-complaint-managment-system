package com.examly.springapp.service;

import com.examly.springapp.model.GrievanceCategory;
import java.util.List;
import java.util.Optional;

public interface GrievanceCategoryService {
    GrievanceCategory save(GrievanceCategory category);
    List<GrievanceCategory> findAll();
    Optional<GrievanceCategory> findById(Long id);
    GrievanceCategory update(Long id, GrievanceCategory category);
    List<GrievanceCategory> search(String query);
}