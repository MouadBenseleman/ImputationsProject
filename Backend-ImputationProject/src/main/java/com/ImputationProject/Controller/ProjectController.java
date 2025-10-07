package com.ImputationProject.Controller;

import java.util.Collection;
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

import com.ImputationProject.model.Lot;
import com.ImputationProject.model.Projet;
import com.ImputationProject.Service.ProjetService;

@RestController
@RequestMapping("/Projet")
@CrossOrigin(origins = "http://localhost:5173")

public class ProjectController {
	
	
	
	 @Autowired
	    private ProjetService projetService;

	    @GetMapping
	    public List<Projet> getAllProjets() {
	        return projetService.getAllProjets();
	    }
	    
	    // get Projet apres authentification du chef de projet 
	    
	    @GetMapping("/chef")
	    public List<Projet> getProjets() {
	        return projetService.getProjetsForAuthenticatedChef();
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Optional<Projet>> getProjetById(@PathVariable Long id) {
	        return ResponseEntity.ok(projetService.getProjetById(id));
	    }
	 
	    @GetMapping("/{projetId}/lots")
	    public ResponseEntity<List<Lot>> getLotsByProjetId(@PathVariable("projetId") Long projetId) {
	        List<Lot> lots = projetService.getLotsByProjetId(projetId);
	        return ResponseEntity.ok(lots);
	    }
	    
	    
	    @PostMapping
	    public Projet createProjet(@RequestBody Projet projet) {
	        return projetService.createProjet(projet);
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<Projet> updateProjet(@PathVariable Long id, @RequestBody Projet projetDetails) {
	        return ResponseEntity.ok(projetService.updateProjet(id, projetDetails));
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteProjet(@PathVariable Long id) {

	        projetService.deleteProjet(id);
	        return ResponseEntity.noContent().build();
	    }
}
