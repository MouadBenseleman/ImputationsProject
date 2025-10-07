package com.ImputationProject.model;



import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.Table;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity 
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name="_user")
@Data @AllArgsConstructor @NoArgsConstructor

public class User {
	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	String username;
    String Email;
    String password; 
    String role;

}



