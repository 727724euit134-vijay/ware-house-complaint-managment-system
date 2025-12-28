package com.examly.springapp.service;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.repository.GrievanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class GrievanceServiceImpl implements GrievanceService {
    @Autowired
    private GrievanceRepository grievanceRepository;

    @Override
    public Grievance save(Grievance grievance) {
        return grievanceRepository.save(grievance);
    }

    @Override
    public List<Grievance> findAll() {
        return grievanceRepository.findAll();
    }

    @Override
    public Optional<Grievance> findById(Long id) {
        return grievanceRepository.findById(id);
    }

    @Override
    public Grievance update(Long id, Grievance grievance) {
        grievance.setId(id);
        return grievanceRepository.save(grievance);
    }
}