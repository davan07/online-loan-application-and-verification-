package com.project.olaav.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
 
import com.project.olaav.entity.Loandocuments;

public interface  LoandocumentsRepository  extends JpaRepository<Loandocuments, Integer> {
	Loandocuments 	findById(int id);

	Loandocuments findByApplicationAndDocument(int id, int document);

	List<Loandocuments> findByApplication(int orElse); 
 
}
