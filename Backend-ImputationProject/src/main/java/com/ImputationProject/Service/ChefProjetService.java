package com.ImputationProject.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ImputationProject.Repository.ChefProjetRepository;
import com.ImputationProject.Repository.ProjetRepository;
import com.ImputationProject.model.ChefProjet;
import com.ImputationProject.model.Projet;

@Service
public class ChefProjetService {
	

    @Autowired
    private ChefProjetRepository chefProjetRepository;
    
    @Autowired
    private ProjetRepository projetRepository;
    
    @Autowired
    private PasswordEncoder encoder;
    
    public List<ChefProjet> getAllChefsDeProjet() {
        return chefProjetRepository.findAll();
    }

    public Optional<ChefProjet> getChefProjetById(Long id) {
        return chefProjetRepository.findById(id);
    }
    

    public List<Projet> getProjetsByChefProjetId(Long chefProjetId) {
        return projetRepository.findByChefProjetId(chefProjetId);
    }

    public ChefProjet createChefProjet(ChefProjet chefProjet) {
    	chefProjet.setPassword(encoder.encode(chefProjet.getPassword()));
    	chefProjet.setRole("ROLE_CHEF_PROJET");
        return chefProjetRepository.save(chefProjet);
    }

    public ChefProjet updateChefProjet(Long id, ChefProjet chefProjetDetails) {
        ChefProjet chefProjet = getChefProjetById(id).get();
        chefProjet.setUsername(chefProjetDetails.getUsername());

        chefProjet.setEmail(chefProjetDetails.getEmail());
        chefProjet.setPassword(encoder.encode(chefProjet.getPassword()));
        chefProjet.setRole(chefProjetDetails.getRole());
        chefProjet.setTelephone(chefProjetDetails.getTelephone());
        chefProjet.setFullname(chefProjetDetails.getFullname());
        return chefProjetRepository.save(chefProjet);
    }

    public void deleteChefProjet(Long id) {
        
        chefProjetRepository.deleteById(id);
    }

}
