package com.project.olaav.service;
 
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;

import com.project.olaav.entity.Admin;

public interface LoginsService {
    void saveUser(Admin user);

    Admin findByUsername(String un);

    List<Admin> findAllUsers();

	boolean checkIfValidOldPassword(Admin user, String password);

	void changeUserPassword(Admin user, String newpassword);

	boolean validation_Password(String password);


	Collection<? extends GrantedAuthority> getAuthorities(String role);
}
