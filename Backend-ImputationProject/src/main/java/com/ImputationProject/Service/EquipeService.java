package com.ImputationProject.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ImputationProject.Repository.EmployeRepository;
import com.ImputationProject.Repository.EquipeRepository;
import com.ImputationProject.model.*;

@Service
public class EquipeService {
	

    @Autowired
    private EquipeRepository equipeRepository;

    @Autowired
    private EmployeRepository employeRepository;
    
    public List<Equipe> getAllEquipes() {
        return equipeRepository.findAll();
    }
    
    public List<Employe> getEmployesByEquipeId(Long equipeId) {
        return employeRepository.findByEquipeId(equipeId);
    }

    public Optional<Equipe> getEquipeById(Long id) {
        return equipeRepository.findById(id);
    }

    public Equipe createEquipe(Equipe equipe) {
        return equipeRepository.save(equipe);
    }

    public Equipe updateEquipe(Long id, Equipe equipeDetails) {
        Equipe equipe = getEquipeById(id).get();
        equipe.setNom(equipeDetails.getNom());
        return equipeRepository.save(equipe);
    }

    public void deleteEquipe(Long id) {
        equipeRepository.deleteById(id);
    }

}
