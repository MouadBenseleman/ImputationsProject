package com.ImputationProject.Repository;

import org.springframework.stereotype.Repository;

import com.ImputationProject.model.ChefProjet;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


@Repository
public interface ChefProjetRepository extends JpaRepository <ChefProjet,Long>{

	Optional<ChefProjet> findByUsername(String username);
	void deleteByProjetId(Long projetId);

}
