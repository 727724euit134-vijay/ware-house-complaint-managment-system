package com.examly.springapp.service;

import com.examly.springapp.model.Department;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface DepartmentService {
    Department save(Department department);
    List<Department> findAll();
    Optional<Department> findById(Long id);
    Department update(Long id, Department department);
    Page<Department> findAll(Pageable pageable);
}