package com.ImputationProject.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ImputationProject.model.Imputation;


@Repository
public interface ImputationRepository extends JpaRepository<Imputation,Long>{

}
