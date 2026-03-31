package com.project.olaav.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
 
import com.project.olaav.entity.Loanapplication;

public interface  LoanapplicationRepository  extends JpaRepository<Loanapplication, Integer> {
	Loanapplication 	findById(int id); 

	List<Loanapplication> findByCustomer(int id);

	List<Loanapplication> findByStatus(int acode);

		List<Loanapplication> findByCustomerAndStatus(int id, int acode);
 
}
