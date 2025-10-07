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

import com.ImputationProject.Service.ChefProjetService;
import com.ImputationProject.model.ChefProjet;
import com.ImputationProject.model.Projet;

@RestController
@RequestMapping("/ChefProjet")
@CrossOrigin(origins = "http://localhost:5173")

public class ChefProjetController {
	
	@Autowired
    private ChefProjetService chefProjetService;

    @GetMapping
    public List<ChefProjet> getAllChefsDeProjet() {
        return chefProjetService.getAllChefsDeProjet();
    }
    
    @GetMapping("/{chefProjetId}/Projets")
    public ResponseEntity<List<Projet>> getProjetsByChefProjetId(@PathVariable("chefProjetId") Long chefProjetId) {
        List<Projet> projets = chefProjetService.getProjetsByChefProjetId(chefProjetId);
        return ResponseEntity.ok(projets);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<ChefProjet>> getChefProjetById(@PathVariable Long id) {
        return ResponseEntity.ok(chefProjetService.getChefProjetById(id));
    }

    @PostMapping
    public ChefProjet createChefProjet(@RequestBody ChefProjet chefProjet) {
        return chefProjetService.createChefProjet(chefProjet);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChefProjet> updateChefProjet(@PathVariable Long id, @RequestBody ChefProjet chefProjetDetails) {
        return ResponseEntity.ok(chefProjetService.updateChefProjet(id, chefProjetDetails));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteChefProjet(@PathVariable Long id) {
        chefProjetService.deleteChefProjet(id);
        return ResponseEntity.noContent().build();
    }

}
