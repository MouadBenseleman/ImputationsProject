package com.ImputationProject.model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data @AllArgsConstructor @NoArgsConstructor

public class ChefProjet extends User {
	

	    @Id  @GeneratedValue(strategy = GenerationType.IDENTITY)
	   
	    private Long id;
	  
	    private String fullname;
	    
	    private String telephone;
	    
	    @OneToMany
	    private Set<Projet> projet= new HashSet<Projet>();

}


