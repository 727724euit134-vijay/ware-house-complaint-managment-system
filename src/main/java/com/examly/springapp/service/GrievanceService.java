package com.examly.springapp.service;

import com.examly.springapp.model.Grievance;
import java.util.List;
import java.util.Optional;

public interface GrievanceService {
    Grievance save(Grievance grievance);
    List<Grievance> findAll();
    Optional<Grievance> findById(Long id);
    Grievance update(Long id, Grievance grievance);
}