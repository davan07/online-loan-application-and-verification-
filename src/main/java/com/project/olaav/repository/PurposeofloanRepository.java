package com.project.olaav.repository;

import org.springframework.data.jpa.repository.JpaRepository;
 
import com.project.olaav.entity.Purposeofloan;

public interface  PurposeofloanRepository  extends JpaRepository<Purposeofloan, Integer> {
	Purposeofloan 	findById(int id);

	Purposeofloan findByName(String name);
 
}
