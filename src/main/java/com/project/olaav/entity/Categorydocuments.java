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
@Table(name="category_documents") 
public class Categorydocuments   {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;    
	private int category;    
	private int  document;    
}
