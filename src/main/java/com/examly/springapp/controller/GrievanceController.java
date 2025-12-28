package com.examly.springapp.controller;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.service.GrievanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {
    @Autowired
    private GrievanceService grievanceService;

    @PostMapping
    public ResponseEntity<Grievance> createGrievance(@RequestBody(required = false) Grievance grievance) {
        if (grievance == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        Grievance savedGrievance = grievanceService.save(grievance);
        return new ResponseEntity<>(savedGrievance, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Grievance>> getAllGrievances() {
        List<Grievance> grievances = grievanceService.findAll();
        if (grievances.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(grievances, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getGrievanceById(@PathVariable Long id) {
        Optional<Grievance> grievance = grievanceService.findById(id);
        if (grievance.isPresent()) {
            return new ResponseEntity<>("Grievance found", HttpStatus.OK);
        }
        return new ResponseEntity<>("Grievance not found", HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Grievance> updateGrievance(@PathVariable Long id, @RequestBody Grievance grievance) {
        Grievance updatedGrievance = grievanceService.update(id, grievance);
        return new ResponseEntity<>(updatedGrievance, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrievance(@PathVariable Long id) {
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}