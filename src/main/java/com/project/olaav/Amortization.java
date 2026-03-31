package com.project.olaav;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

public class Amortization {
	private float  loan_amount;
	private int  term_years;
	private float  interest;
	private int  terms;
	private int  period; 
	private float  principal;
	private float  balance;
	private float  term_pay;
	
	

	public   Amortization(Hashtable<String,Object> data)
	{ 
			
			this.loan_amount 	= (float) data.get("loan_amount");
			this.term_years 	= (int) data.get("term_years");
			this.interest 	= (float) data.get("interest");
			this.terms 		= (int) data.get("terms");
			
			this.terms = (this.terms == 0) ? 1 : this.terms;

			this.period = this.terms * this.term_years;
			this.interest = (this.interest/100) / this.terms;
        
			 
	}

	 

	private Hashtable<String, Float>    calculate()
	{	
		Hashtable<String,Float> results =new Hashtable<String,Float>();
		float deno = (float) (1 - 1 / Math.pow((1+ this.interest),this.period));

		this.term_pay = (this.loan_amount * this.interest) / deno;
		float interest1 = this.loan_amount * this.interest;

		this.principal = this.term_pay - interest1;
		this.balance = this.loan_amount - this.principal;
		
		if(this.balance<0) { 
			results.put("payment" ,(float) 0);
			results.put("interest" , (float) 0);
			results.put("principal",(float) 0);  
			results.put("balance", (float) 0);     
		}
		else {
		results.put("payment" ,this.term_pay);
		results.put("interest" , interest1);
		results.put("principal",this.principal);  
		results.put("balance", this.balance);    
		}
		return  results;
	}

	public   Hashtable<String, Object> getSummary()
	{
		this.calculate();
		float total_pay = this.term_pay *  this.period;
		float total_interest = total_pay - this.loan_amount;
		Hashtable<String,Object> results =new Hashtable<String,Object>();
		results.put("total_pay" ,total_pay);
		results.put("total_interest" , total_interest);
		return results;
	}

	public  List<Hashtable<String, Float>> getSchedule ()
	{
		List<Hashtable<String, Float>> schedule =new ArrayList<Hashtable<String, Float>>();
		//this.balance=this.loan_amount;
		while  (this.balance >= 0) {  
			 schedule.add( this.calculate());
			this.loan_amount = this.balance;
			
			this.period--;
		}

		return schedule;

	}
 
}
