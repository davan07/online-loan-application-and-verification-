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
@Table(name="loanapplications") 
public class Loanapplication   {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id; 
	private int customer;
	private int category;
	private int sourceofincome;
	private String incomedetails;
	private float annualincome;
	private float anualdebt; 
	private int purpose;
	private float loanamount;
	private int tenure;
	private float interestrate;
	private Date applieddate;
	private int status;
	private int creditscore;
	private Date scorerdate;
	private Date verifierdate;
	private Date approverdate;
	private String comments;
	private Date sanctiondate;
	private Timestamp creationtime;
	private Timestamp updationtime;

}
