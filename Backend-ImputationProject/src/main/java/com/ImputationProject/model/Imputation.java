package com.ImputationProject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity 
@Data @AllArgsConstructor @NoArgsConstructor

public class Imputation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; 
	
	 private int heures;

	 @ManyToOne
	 @JoinColumn(name = "employe_id")
	 private User employe;
	 
	 @ManyToOne
	 @JoinColumn(name = "projet_id")
	 private Projet projet;

	 @ManyToOne
	 @JoinColumn(name = "lot_id")
	 private Lot lot;

	 private boolean valide;

}
