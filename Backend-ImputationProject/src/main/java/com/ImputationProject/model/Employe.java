package com.ImputationProject.model;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data @AllArgsConstructor @NoArgsConstructor

public class Employe extends User{
	
	    @Id 
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private String Metier;
	    private String telephone;
	    private Double tjm; // Taux Journalier Moyen
	    private Double salaireHoraire;
	    
	    @OneToMany
	    private Set <Imputation> imputation = new HashSet<Imputation>();
	    
	    @ManyToOne
	    private Equipe equipe;
	

}
