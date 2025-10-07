package com.ImputationProject.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ImputationProject.model.Equipe;

@Repository
public interface EquipeRepository extends JpaRepository<Equipe,Long>{

}
