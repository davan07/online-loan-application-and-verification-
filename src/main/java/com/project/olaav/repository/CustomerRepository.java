package com.project.olaav.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
 
import com.project.olaav.entity.Customer;

public interface  CustomerRepository  extends JpaRepository<Customer, Integer> {
	Customer	findById(int id);
    Customer findByMobile(String mobile);
	Customer findByEmail(String email);
}
