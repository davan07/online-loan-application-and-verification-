package com.project.olaav.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
 
import com.project.olaav.entity.Loanemi;

public interface  LoanemiRepository  extends JpaRepository<Loanemi, Integer> {
	Loanemi 	findById(int id);

	List<Loanemi> findByLoan(int id); 
 
}
