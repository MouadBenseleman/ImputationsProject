package com.ImputationProject.model;

import java.util.HashSet;

import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data @Table
@AllArgsConstructor @NoArgsConstructor

public class Projet {
	
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String Nom;
    @Enumerated(EnumType.STRING)
	private Etat etat;
	private Double budget;
	private int HeuresTolal;
	
	
	
	@OneToMany(mappedBy = "projet")
    private Set<Lot> lots = new HashSet<>();
	
	  @ManyToOne
	  @JoinColumn(name = "chef_projet_id")
    private ChefProjet chefProjet;	
	
    // Méthode pour calculer le budget restant après validation des imputations
	
    public Double calculerBudgetRestant() {
        double totalDepenses = 0;
        for (Lot lot : lots) {
            for (Imputation imputation : lot.getImputations()) {
                if (imputation.isValide()) {
                    Employe employe = (Employe) imputation.getEmploye();
                    totalDepenses += employe.getSalaireHoraire() * imputation.getHeures();
                }
            }
        }
        return budget - totalDepenses;
    }
	
	

}
