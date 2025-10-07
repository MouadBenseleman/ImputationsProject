package com.ImputationProject.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ImputationProject.model.Lot;

@Repository
public interface LotRepository extends JpaRepository<Lot,Long>{
	
	List<Lot> findByProjetId(Long projetId);

}
