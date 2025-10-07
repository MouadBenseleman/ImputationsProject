package com.ImputationProject.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ImputationProject.model.Projet;


@Repository
public interface ProjetRepository extends JpaRepository<Projet,Long> {
	
	  @Query("SELECT l.nom FROM Lot l WHERE l.projet.id = :projetId")
	    List<String> findTaskNamesByProjectId(@Param("projetId") Long projetId);
	  
	    List<Projet> findByChefProjetId(Long chefProjetId);

	   
}
