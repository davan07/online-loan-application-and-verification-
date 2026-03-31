package com.project.olaav.entity;
 
import java.sql.Date;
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
@Table(name="customers") 
public class Customer   {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id; 
	private String firstname; 
	private String lastname;
	private String gender;
	private Date dob;
	private String otp;
	private String email; 
	private String mobile;
	private String address; 
	private int city;  
	private String pincode; 
	private int status;
	private String maritalstatus;
	private Timestamp creationtime;
	private Timestamp updationtime;
	public String getName() {
		// TODO Auto-generated method stub
		return this.firstname+" "+this.lastname;
	}
	public boolean isNull() {
		 return this.firstname==null || this.lastname==null || this.gender==null || this.dob==null || this.email==null || this.maritalstatus==null;
	} 
	 
}
