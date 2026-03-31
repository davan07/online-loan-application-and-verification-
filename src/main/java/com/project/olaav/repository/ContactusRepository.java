package com.project.olaav.repository;

import org.springframework.data.jpa.repository.JpaRepository;
 
import com.project.olaav.entity.Contactus;

public interface  ContactusRepository  extends JpaRepository<Contactus, Integer> {
	Contactus	findById(int id);

	Contactus findByName(String name);	
}
