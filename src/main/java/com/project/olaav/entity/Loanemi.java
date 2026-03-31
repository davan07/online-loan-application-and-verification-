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
@Table(name="loan_emis") 
public class Loanemi   {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;  
	private int loan;
	private Date enddate;
	private float emiprincipal;
	private float emiinterest;
	private float emi;
	private int status;
	private Date paidon;
	private float paidamount;
	private float balanceprincipal;
	private Timestamp creationtime;
	private Timestamp updationtime;
 

}
