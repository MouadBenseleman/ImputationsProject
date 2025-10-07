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

import com.ImputationProject.Service.EquipeService;
import com.ImputationProject.model.Employe;
import com.ImputationProject.model.Equipe;

@RestController
@RequestMapping("/Equipe")
@CrossOrigin(origins = "http://localhost:5173")

public class EquipeController {
	
	   @Autowired
	    private EquipeService equipeService;

	    @GetMapping
	    public List<Equipe> getAllEquipes() {
	        return equipeService.getAllEquipes();
	    }

	    @GetMapping("/{equipeId}/Employes")
	    public ResponseEntity<List<Employe>> getEmployesByEquipeId(@PathVariable("equipeId") Long equipeId) {
	        List<Employe> employes = equipeService.getEmployesByEquipeId(equipeId);
	        return ResponseEntity.ok(employes);
	    }
	    
	    @GetMapping("/{id}")
	    public ResponseEntity<Optional<Equipe>> getEquipeById(@PathVariable Long id) {
	        return ResponseEntity.ok(equipeService.getEquipeById(id));
	    }

	    @PostMapping
	    public Equipe createEquipe(@RequestBody Equipe equipe) {
	        return equipeService.createEquipe(equipe);
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<Equipe> updateEquipe(@PathVariable Long id, @RequestBody Equipe equipeDetails) {
	        return ResponseEntity.ok(equipeService.updateEquipe(id, equipeDetails));
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteEquipe(@PathVariable Long id) {
	        equipeService.deleteEquipe(id);
	        return ResponseEntity.noContent().build();
	    }

}
