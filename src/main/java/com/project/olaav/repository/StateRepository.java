package com.project.olaav.repository;

import org.springframework.data.jpa.repository.JpaRepository;
 
import com.project.olaav.entity.State;

public interface  StateRepository  extends JpaRepository<State, Integer> {
	State	findById(int id);

	State findByName(String name);	
}
