package com.project.olaav.controller;
 
 
import com.project.olaav.Loanstatus;
import com.project.olaav.Amortization;
import com.project.olaav.CommonFuns; 
import com.project.olaav.LoginTypes;
import com.project.olaav.Maritalstatus;
import com.project.olaav.entity.*;
import com.project.olaav.repository.*;
import com.project.olaav.service.LoginsService;

import jakarta.annotation.Resource;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Hashtable;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority; 
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;

@Controller
public class ApproverController { 
	 
    @Resource    private CustomerRepository members; 
    @Resource    private CitiesRepository                cities; 
    @Resource    private StateRepository                 states;  
    @Resource    private CategoryRepository     categories;  
    @Resource    private ContactusRepository contactus;   
    @Resource    private LoanapplicationRepository applications;  
    @Resource    private  CallbackrequestsRepository  callbackrequests; 
    @Resource    private     CategorydocumentsRepository  catdocuments;  
    @Resource    private     DocumentRepository documents;  
    @Resource    private    LoandocumentsRepository loandocuments;  
    @Resource    private    LoanemiRepository loanemi; 
    @Resource    private    PurposeofloanRepository purposeofloan;
    @Resource    private    SettingsRepository settings; 
    @Resource    private    SourceofincomeRepository sourceofincome;
	
    @Resource
	  private CardcheckRepository cardchecks; 
	
	 
	 @GetMapping("/approver/dashboard")
	    public String dashboard(HttpServletRequest request,Model m){       
		    System.out.println("sajdhkjsahk");
	        return "approver/dashboard";
	    }  
	 
	 
	 @GetMapping("/approver/loanapplications")
	    public String loanapplications(HttpServletRequest request,Model m){       
			 
			
			 List<Hashtable < String, Object >> lst = new ArrayList<Hashtable <String, Object  >> ();  
	    	  Hashtable < String, Object > arr = new Hashtable <String, Object> ();
	    	  for( Loanapplication dc: applications.findByStatus(Loanstatus.Verified.acode()))
	    	  {
	    		  arr = new Hashtable <String, Object> (); 
				  arr.put("id", dc.getId());
	    		  arr.put("category",categories.findById( dc.getCategory()).getName());
	    		  arr.put("loanamount", dc.getLoanamount());
	    		  arr.put("sstatus",Loanstatus.getName( dc.getStatus()));
	    		  arr.put("status",  dc.getStatus());
	    		  arr.put("creationtime", dc.getCreationtime());
	    		  arr.put("updationtime",dc.getUpdationtime() );
	    		   lst.add(arr);
	    	  }
	    	  m.addAttribute("documents", lst);
			
			
		    m.addAttribute("applications", lst);
	        return "approver/loanapplications";
	    }  

	 
	 
	 
	 @GetMapping("/approver/viewapplication/{id}")
	    public String viewapplication(@PathVariable int id, HttpServletRequest request,Model m){   
	    	  Loanapplication application = applications.findById(id);    
			    Customer me = members.findById(
			    		application.getCustomer());
				     
			    	  m.addAttribute("user",me );     
	          m.addAttribute("loanapplication", application); 
	          m.addAttribute("category", categories.findById(application.getCategory()).getName());
	          m.addAttribute("sourceofincome", sourceofincome.findById(application.getSourceofincome()).getName());
	          m.addAttribute("purpose", purposeofloan.findById(application.getPurpose()).getName());
	          m.addAttribute("incomedetails", application.getIncomedetails());
	          m.addAttribute("annualincome",  application.getAnnualincome() ); 
	          m.addAttribute("annualdebt",  application.getAnualdebt() );
	          m.addAttribute("loanamount",  application.getLoanamount() );
	          m.addAttribute("tenure",  application.getTenure() );
	          m.addAttribute("applieddate",  application.getApplieddate() );
	          m.addAttribute("status",  Loanstatus.getName( application.getStatus()) );
	          m.addAttribute("comments",  application.getComments());
	          m.addAttribute("interestrate",  application.getInterestrate());
	          m.addAttribute("sanctiondate",  application.getSanctiondate()); 
	          

	          m.addAttribute("dtiratio", String.format("%.2f",(application.getAnualdebt()/application.getAnnualincome())*100)+"%"); 
	    	  List<Hashtable < String, Object >> lst = new ArrayList<Hashtable <String, Object  >> ();  
	    	  Hashtable < String, Object > arr = new Hashtable <String, Object> ();
	    	  for( Loandocuments dc: loandocuments.findByApplication(id))
	    	  {
	    		  arr = new Hashtable <String, Object> (); 
				  arr.put("id", dc.getId());
	    		  arr.put("file", dc.getFilename());
	    		  arr.put("status", dc.getStatus());
	    		  arr.put("document",documents.findById(dc.getDocument()).getName()); 
	    		  lst.add(arr);
	    	  }
	    	  m.addAttribute("documents", lst);
		   
	     
	    	  return "approver/viewapplication";
	    }  
	 
	    
	    
	     @PostMapping("/approver/saveloanapplication") 
	    @ResponseBody
		   public  Hashtable < String, Object > saveloanapplication( MultipartHttpServletRequest request) throws  Exception   {
		     Hashtable < String, Object > arr = new Hashtable < > ();  
		      
		     arr.put("success",  0);  
		     try {  
		    	 int id=CommonFuns.cint(CommonFuns.valueOf(request.getParameter("id"),"0"));
		         Loanapplication obj;
		         
		         int status=CommonFuns.cint(CommonFuns.valueOf(request.getParameter("status"),"0")); 
		         String comments=request.getParameter("remarks");
		         
		         obj=applications.findById(id);  
		         if(status==1)
		            obj.setStatus( Loanstatus.Approved.acode());
		         else
		        	  obj.setStatus( Loanstatus.Rejected.acode());

		         obj.setApproverdate(Date.valueOf(CommonFuns.ctm().toLocalDateTime().toLocalDate()));
		         obj.setComments(comments);
		         applications.save(obj); 
		         if(status==1)
		         {
		        	 Date dt=Date.valueOf(CommonFuns.ctm().toLocalDateTime().toLocalDate());
		        	 float interestrates=categories.findById(obj.getCategory()).getInterestrate();
		        	 obj.setSanctiondate(dt);
		        	 obj.setInterestrate(interestrates);
			         applications.save(obj); 
			         Hashtable<String, Object> data =new  Hashtable<String, Object>();
			         data.put("loan_amount",obj.getLoanamount());
			         data.put("term_years",obj.getTenure());
			         data.put("interest",obj.getInterestrate());
			         data.put("terms",obj.getTenure()); 
			         Amortization emis=new Amortization(data);

		        	  
			         for(Hashtable<String, Float> emi:emis.getSchedule())
			         {
			        	// System.out.println(emi);
			        	 Loanemi eobj=new Loanemi();
			        	 eobj.setLoan(obj.getId());
			        	 eobj.setEnddate(dt);
			        	 eobj.setEmiprincipal(emi.get("payment")-emi.get("interest"));
			        	 eobj.setEmiinterest(emi.get("interest"));
			        	 eobj.setEmi(emi.get("payment"));
			        	 eobj.setBalanceprincipal(emi.get("balance")); 
			        	 loanemi.save(eobj);
			        	 dt =Date.valueOf(LocalDate.parse(dt.toString()).plusMonths(1));
			         }
			         
		         }
		         arr.put("message", "Updated"); 
			     arr.put("success",  1); 
		          
		     }
		     catch(Exception e){ 
		    	 arr.put("message", e.getMessage());
		     }
		    
		    	  
		     return  arr;
		   }
 
}