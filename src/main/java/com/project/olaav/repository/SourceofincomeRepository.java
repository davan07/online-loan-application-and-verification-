package com.project.olaav.repository;

import org.springframework.data.jpa.repository.JpaRepository;
 
import com.project.olaav.entity.Sourceofincome;

public interface  SourceofincomeRepository  extends JpaRepository<Sourceofincome, Integer> {
	Sourceofincome 	findById(int id);

	Sourceofincome findByName(String name);
 
}
