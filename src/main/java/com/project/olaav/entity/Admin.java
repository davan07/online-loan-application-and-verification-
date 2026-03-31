package com.project.olaav.entity;
 
import java.sql.Timestamp;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="Admin") 
public class Admin   {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String type;
	private String name; 
	private String password;
	private String email; 
	private String mobile; 
	private int status;
	private Timestamp creationtime;
	private Timestamp updationtime; 
	 
}
