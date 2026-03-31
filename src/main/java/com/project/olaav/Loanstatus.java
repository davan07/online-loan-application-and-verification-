package com.project.olaav;

public enum Loanstatus {  
	Draft (-2,"Draft"), 
	Rejected (-1,"Rejected"), 
	Applied (0,"Applied"), 
	Credtscored (1,"Credtscored"), 
	Verified (2,"Verified"), 
	Approved (3,"Approved") ;  
	
	private int acode;
	private String aname;
	Loanstatus(int code,String name)
	{
		this.acode=code;
		this.aname=name;
	}
	
	
	public int acode() {return acode;}
	public String aname() {return aname;} 
	
	public static String getName(int code)
	{
		for(Loanstatus s: Loanstatus.values())
			if(s.acode()==code)
		       return s.aname();
		return "";
	}
}
