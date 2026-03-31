package com.project.olaav.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
 
import com.project.olaav.entity.Admin;

public interface  AdminRepository  extends JpaRepository<Admin, Integer> {
	Admin	findById(int id);

	Admin findByEmail(String un);

	int  countByType(String name);

	List<Admin> findByType(String name);

	Admin findByMobile(String mobile);

	List<Admin>  findByTypeAndStatus(String name, int i); 
 
}
