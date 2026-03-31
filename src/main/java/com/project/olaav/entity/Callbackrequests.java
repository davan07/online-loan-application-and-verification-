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
@Table(name="callbackrequests") 
public class Callbackrequests   {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id; 
	private int user;
	private String name;  
	private String email; 
	private String mobile; 
	private int status;
	private Timestamp creationtime;
	private Timestamp updationtime;  
}
