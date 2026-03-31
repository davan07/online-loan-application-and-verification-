package com.project.olaav.repository;

import com.project.olaav.entity.Cardcheck;
  
import org.springframework.data.jpa.repository.JpaRepository; 

public interface CardcheckRepository extends JpaRepository<Cardcheck, Long> {
	Cardcheck findById(long id);

	Cardcheck findByCardno (String name); 
}


 