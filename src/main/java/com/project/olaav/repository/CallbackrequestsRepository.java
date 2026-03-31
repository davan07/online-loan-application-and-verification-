package com.project.olaav.repository;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
 
import com.project.olaav.entity.Callbackrequests; 

public interface  CallbackrequestsRepository  extends JpaRepository<Callbackrequests, Integer> {
	Callbackrequests	findById(int id); 


	List<Callbackrequests> findByStatus(int acode, Sort descending);
}
