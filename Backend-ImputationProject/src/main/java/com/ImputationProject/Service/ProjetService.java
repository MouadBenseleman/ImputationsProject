package com.ImputationProject.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.ImputationProject.model.ChefProjet;
import com.ImputationProject.model.Lot;
import com.ImputationProject.model.Projet;

import jakarta.transaction.Transactional;

import com.ImputationProject.Repository.*;
import org.springframework.security.core.Authentication;
@Service
public class ProjetService {
	
    @Autowired
    private ProjetRepository projetRepository;
    
    @Autowired
    private LotRepository lotRepository;
    
    @Autowired
    private ChefProjetRepository chefProjetRepository;
    
    @Autowired
    private UserInfoService userDetailsService;
    
  
    public List<Projet> getAllProjets() {
        return projetRepository.findAll();
    }

    public Optional<Projet> getProjetById(Long id) {
        return projetRepository.findById(id);
    }
    
    public List<Lot> getLotsByProjetId(Long projetId) {
        return lotRepository.findByProjetId(projetId);
    }
    
    public List<String> getTaskNamesByProjectId(Long projetId) {
        return projetRepository.findTaskNamesByProjectId(projetId);
    }

    public Projet createProjet(Projet projet) {
        return projetRepository.save(projet);
    }

    public Projet updateProjet(Long id, Projet projetDetails) {
       
    	Projet projet = getProjetById(id).get();
    	
        projet.setNom(projetDetails.getNom());
        projet.setEtat(projetDetails.getEtat());
        projet.setBudget(projetDetails.getBudget());
        projet.setHeuresTolal(projetDetails.getHeuresTolal());
        // je doit  verifier 
      // projet.setChefProjet(projetDetails.getChefProjet());
        
        return projetRepository.save(projet);
    }

    @Transactional
    public void deleteProjet(Long id) {
    	 chefProjetRepository.deleteByProjetId(id);
    	 projetRepository.deleteById(id);;
    }

    // avoir la liste des projets avec l'authetification d'Un chef de projet
    
    public List<Projet> getProjetsForAuthenticatedChef() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        ChefProjet chef = (ChefProjet) userDetailsService.loadUserByUsername(username);

        // Filtrer les projets en fonction du chef de projet
        return projetRepository.findByChefProjetId(chef.getId());
    }

}
