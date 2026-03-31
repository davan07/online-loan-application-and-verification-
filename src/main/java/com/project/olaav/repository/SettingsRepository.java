package com.project.olaav.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.olaav.entity.Setting;

public interface SettingsRepository extends JpaRepository<Setting, Integer> {
	Setting findById(int id); 
	Setting findBySkey(String key); 
}
