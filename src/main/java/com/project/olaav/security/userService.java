package com.project.olaav.security;

import java.util.Hashtable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.project.olaav.entity.Category;
import com.project.olaav.entity.City;
import com.project.olaav.entity.Admin;
import com.project.olaav.repository.CategoryRepository;
import com.project.olaav.repository.CitiesRepository;
import com.project.olaav.service.LoginsService;

import jakarta.annotation.Resource;
 

@Component
public class userService {
	@Autowired 
	private LoginsService memberService;  

    @Resource    private CategoryRepository     categories;  
    @Resource    private CitiesRepository                cities;
	 
	public String getUserName()
	{
		Admin user = memberService.findByUsername(
	  		      SecurityContextHolder.getContext().getAuthentication().getName()); 
		if(user!=null)
		     return user.getName();
		else
			 return "";
	}
	
	public String getUserType()
	{
		Admin user = memberService.findByUsername(
	  		      SecurityContextHolder.getContext().getAuthentication().getName());  
		if(user!=null)
		     return user.getType();
		else
			 return "";
	}
	
	
	public List<Category> getCategories()
	{ 
		return categories.findAll();
	}
	

	public List<City> getCities()
	{ 
		return cities.findAll();
	}
	   
}
