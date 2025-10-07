package com.ImputationProject.Repository;

import org.springframework.stereotype.Repository;

import com.ImputationProject.model.Employe;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;



@Repository
public interface EmployeRepository extends JpaRepository<Employe,Long>{

	
	List<Employe> findByEquipeId(Long EquipeID );

	Optional<Employe> findByUsername(String username);

	
}
