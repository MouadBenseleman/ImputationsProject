package com.ImputationProject.Controller;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ImputationProject.Service.ImputationService;
import com.ImputationProject.Service.UserInfoDetails;
import com.ImputationProject.Service.UserInfoService;
import com.ImputationProject.model.*;

@RestController
@RequestMapping("/Imputation")
@CrossOrigin(origins = "http://localhost:5173")

public class ImputationController {
	
	  @Autowired
	    private ImputationService imputationService;
	  

	    @Autowired
	    private UserInfoService userInfoService;

	
	    @GetMapping
	    public List<Imputation> getAllImputations() {
	        return imputationService.getAllImputations();
	    }

	    
	    @GetMapping("/{id}")
	    public ResponseEntity<Optional<Imputation>> getImputationById(@PathVariable Long id) {
	        return ResponseEntity.ok(imputationService.getImputationById(id));
	    }

	  
	    @PostMapping
	    public Imputation createImputation(@RequestBody Imputation imputation) {
	        return imputationService.saveImputation(imputation);
	    }

	    // valider Imputation 
	    
	    @PutMapping("/{id}/valider")
	    public ResponseEntity<String> validerImputation(@PathVariable Long id) {
	        // Récupérer l'imputation
	        Optional<Imputation> optionalImputation = imputationService.getImputationById(id);
	        
	        if (optionalImputation.isPresent()) {
	            Imputation imputation = optionalImputation.get();
	            
	            // Vous pouvez directement valider l'imputation sans vérifier l'utilisateur
	            imputationService.validerImputation(id);
	            return ResponseEntity.ok("Imputation validée avec succès.");
	        } else {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Imputation non trouvée.");
	        }
	    }
	    
	    
	    @PutMapping("/{id}")
	    public ResponseEntity<Imputation> updateImputation(@PathVariable Long id, @RequestBody Imputation imputationDetails) {
	        return ResponseEntity.ok(imputationService.updateImputation(id, imputationDetails));
	    }

	  
	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteImputation(@PathVariable Long id) {
	        imputationService.deleteImputation(id);
	        return ResponseEntity.noContent().build();
	    }

}
