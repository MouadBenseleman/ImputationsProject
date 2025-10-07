package com.ImputationProject.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ImputationProject.Service.EmployeService;
import com.ImputationProject.model.Employe;


@RestController
@RequestMapping("/Employe")
@CrossOrigin(origins = "http://localhost:5173")


public class EmployeController {
	
	 @Autowired
	    private EmployeService employeService;

	    @GetMapping
	    public List<Employe> getAllEmployes() {
	        return employeService.getAllEmployes();
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Optional<Employe>> getEmployeById(@PathVariable Long id) {
	        return ResponseEntity.ok(employeService.getEmployeById(id));
	    }

	    @PostMapping
	    public Employe createEmploye(@RequestBody Employe employe) {
	        return employeService.createEmploye(employe);
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<Employe> updateEmploye(@PathVariable Long id, @RequestBody Employe employeDetails) {
	        return ResponseEntity.ok(employeService.updateEmploye(id, employeDetails));
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteEmploye(@PathVariable Long id) {
	        employeService.deleteEmploye(id);
	        return ResponseEntity.noContent().build();
	    }

}
