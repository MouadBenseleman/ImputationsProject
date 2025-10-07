package com.ImputationProject.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ImputationProject.Repository.ImputationRepository;
import com.ImputationProject.Repository.ProjetRepository;
import com.ImputationProject.model.*;

@Service
public class ImputationService {
	
	 @Autowired
	    private ImputationRepository imputationRepository;
	 
	 @Autowired
	    private ProjetRepository projetRepository;

	    public List<Imputation> getAllImputations() {
	        return imputationRepository.findAll();
	    }

	    public Optional<Imputation> getImputationById(Long id) {
	        return imputationRepository.findById(id);
	        }

	    
	    
	    public Imputation saveImputation(Imputation imputation) {
	        imputation.setValide(false);  // Par défaut, valide est false
	        return imputationRepository.save(imputation);
	    }
	    
	    // Validation de L'imputation 
	    
	    public Imputation validerImputation(Long imputationId) {
	        Imputation imputation = imputationRepository.findById(imputationId)
	            .orElseThrow(() -> new RuntimeException("Imputation non trouvée"));
	        
	        // Marquer l'imputation comme validée
	        imputation.setValide(true);

	        // Calculer l'impact sur le budget du projet
	        Projet projet = imputation.getProjet();
	        double depense = ((Employe) imputation.getEmploye()).getSalaireHoraire() * imputation.getHeures();
	        projet.setBudget(projet.getBudget() - depense);
	        projet.setHeuresTolal(projet.getHeuresTolal()-imputation.getHeures());
	        if(projet.getBudget()== 0 && projet.getHeuresTolal()==0) {
	        	projet.setEtat(Etat.TERMINE);       }


	        // Sauvegarder les modifications
	        imputationRepository.save(imputation);
	        projetRepository.save(projet);

	        return imputation;
	    }


	    public Imputation updateImputation(Long id, Imputation imputationDetails) {
	        Imputation imputation = getImputationById(id).get();
	        imputation.setHeures(imputationDetails.getHeures());
	        imputation.setEmploye(imputationDetails.getEmploye());
	        imputation.setLot(imputationDetails.getLot());
	        imputation.setValide(imputationDetails.isValide());
	        return imputationRepository.save(imputation);
	    }

	    public void deleteImputation(Long id) {
	       
	        imputationRepository.deleteById(id);
	    }

}
