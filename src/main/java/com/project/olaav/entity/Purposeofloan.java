package com.project.olaav.entity;
 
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
@Table(name="purposeofloan") 
public class Purposeofloan   {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id; 
	private String name; 
	private String description;  
}
