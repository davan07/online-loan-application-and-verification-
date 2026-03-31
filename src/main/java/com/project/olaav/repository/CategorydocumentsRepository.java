package com.project.olaav.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
 
import com.project.olaav.entity.Categorydocuments;

public interface  CategorydocumentsRepository  extends JpaRepository<Categorydocuments, Integer> {
	Categorydocuments 	findById(int id);

	List<Categorydocuments> findByCategory(int id);

	List<Categorydocuments>  findByDocument(int id); 
 
}
