package com.ImputationProject.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ImputationProject.Repository.*;
import com.ImputationProject.model.Employe;

@Service
public class EmployeService {
	 @Autowired
	    private EmployeRepository employeRepository;
	 @Autowired
	    private PasswordEncoder encoder;

	    public List<Employe> getAllEmployes() {
	        return employeRepository.findAll();
	    }

	    public Optional<Employe> getEmployeById(Long id) {
	        return employeRepository.findById(id);
	    }

	    public Employe createEmploye(Employe employe) {
	    	employe.setPassword(encoder.encode(employe.getPassword()));
	        return employeRepository.save(employe);
	    }

	    public Employe updateEmploye(Long id, Employe employeDetails) {
	        Employe employe = getEmployeById(id).get();
	        employe.setUsername(employeDetails.getUsername());
	        employe.setEmail(employeDetails.getEmail());
	        employe.setPassword(encoder.encode(employe.getPassword()));
	        employe.setRole(employeDetails.getRole());
	        employe.setMetier(employeDetails.getMetier());
	        employe.setTelephone(employeDetails.getTelephone());
	        employe.setTjm(employeDetails.getTjm());
	        employe.setSalaireHoraire(employeDetails.getSalaireHoraire());
	        employe.setEquipe(employeDetails.getEquipe());
	        return employeRepository.save(employe);
	    }

	    public void deleteEmploye(Long id) {
	      
	        employeRepository.deleteById(id);
	    }

}
