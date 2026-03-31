package com.project.olaav.repository;

import org.springframework.data.jpa.repository.JpaRepository;
 
import com.project.olaav.entity.Document;

public interface  DocumentRepository  extends JpaRepository<Document, Integer> {
	Document 	findById(int id);

	Document findByName(String name);
 
}
