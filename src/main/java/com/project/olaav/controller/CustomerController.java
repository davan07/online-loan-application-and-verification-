package com.project.olaav.controller;
 
 
import com.project.olaav.Loanstatus;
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
public class CustomerController { 
	 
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
	
	 
	 @GetMapping("/customer/dashboard")
	    public String dashboard(HttpServletRequest request,Model m){       
	    	Customer me = members.findByMobile(SecurityContextHolder.getContext().getAuthentication().getName());
	    	m.addAttribute("user", me);
	    	
	    	long totalApps = 0;
	    	long approvedLoans = 0;
	    	double totalAmount = 0.0;
	    	
	    	if(me != null) {
	    		for(Loanapplication app : applications.findByCustomer(me.getId())) {
	    			totalApps++;
	    			totalAmount += app.getLoanamount();
	    			if(app.getStatus() == Loanstatus.Approved.acode()) {
	    				approvedLoans++;
	    			}
	    		}
	    	}
	    	
	    	m.addAttribute("totalApps", totalApps);
	    	m.addAttribute("approvedLoans", approvedLoans);
	    	m.addAttribute("totalAmount", String.format("%.2f", totalAmount));
            
	        return "customer/dashboard";
	    }
	 
	 @GetMapping("/customer/loanapplications")
	    public String loanapplications(HttpServletRequest request,Model m){       
			Customer me = members.findByMobile(
		  		      SecurityContextHolder.getContext().getAuthentication().getName());
			
			 List<Hashtable < String, Object >> lst = new ArrayList<Hashtable <String, Object  >> ();  
	    	  Hashtable < String, Object > arr = new Hashtable <String, Object> ();
	    	  for( Loanapplication dc: applications.findByCustomer(me.getId()))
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
	        return "customer/loanapplications";
	    }  

	 @GetMapping("/customer/loancalculator")
	    public String loancalculator(HttpServletRequest request,Model m){       
		    
	        return "customer/loancalculator";
	    }  
	 @GetMapping({"/customer/newapplication","/customer/editapplication/{id}"})
	    public String newapplication(@PathVariable Optional<Integer> id, HttpServletRequest request,Model m){       
		    Customer me = members.findByMobile(
	  		      SecurityContextHolder.getContext().getAuthentication().getName());
		   
		   if(me.isNull())
		   {
			   m.addAttribute("error",  "Please update your profile to continue aplly for loan");
			   return  editprofile(m);
		   }
 
	    	m.addAttribute("user",me );   
	    	m.addAttribute("sourceofincome",sourceofincome.findAll() );   
	    	m.addAttribute("purposeofloan",purposeofloan.findAll() );   
	    	m.addAttribute("categories",	categories.findAll() );    
	    	  List<Hashtable < String, Object >> lst = new ArrayList<Hashtable <String, Object  >> ();  
	    	  Hashtable < String, Object > arr = new Hashtable <String, Object> ();
	    	  for( Document dc: documents.findAll())
	    	  {
	    		  arr = new Hashtable <String, Object> (); 
				  arr.put("id", dc.getId());
	    		  arr.put("name", dc.getName());
	    		  arr.put("desc", dc.getDescription());
	    		  arr.put("categories", catdocuments.findByDocument(dc.getId()).stream().map(e->String.valueOf( e.getCategory())).collect(Collectors.joining(",")));
	    		  lst.add(arr);
	    	  }
	    	  m.addAttribute("documents", lst);
		   
	    	  if(id.orElse(0).compareTo(0)!=0)
	    	  { 
		    	  m.addAttribute("loanapplication", applications.findById((int)id.orElse(0))); 
		    	          m.addAttribute("loandocs", loandocuments.findByApplication((int)id.orElse(0)));
	    	  } 
	    	  else
	    	  {
	    		  Hashtable<String,Integer> la=new Hashtable<>();
	    		  la.put("category",0);
	    		  la.put("incomedetails",0);
	    		  la.put("annualincome",0);
	    		  la.put("sourceofincome",0);
	    		  la.put("anualdebt",0);
	    		  la.put("purpose",0);
	    		  la.put("loanamount",0);
	    		  la.put("tenure",0);
	    		  m.addAttribute("loanapplication",la);
	    	  
	    	  }
	    	  return "customer/apply";
	    }  
	 
	 
	 @GetMapping("/customer/viewapplication/{id}")
	    public String viewapplication(@PathVariable int id, HttpServletRequest request,Model m){       
		    Customer me = members.findByMobile(
	  		      SecurityContextHolder.getContext().getAuthentication().getName());
		     
	    	  m.addAttribute("user",me );     
	    	  Loanapplication application = applications.findById(id);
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
		   
	     
	    	  return "customer/viewapplication";
	    }  
	 
	    @GetMapping("/customer/editprofile")
	    public String editprofile(Model model) {
	    	Customer user = members.findByMobile(
	  		      SecurityContextHolder.getContext().getAuthentication().getName());
	    	  
	    	model.addAttribute("user",user );   
	    	model.addAttribute("maritalstatuses", Maritalstatus.values());
	    	return "customer/myprofile";
	    } 
	    @GetMapping("/debug123")
	    public String debug123(Model model) {
	    	Customer user = new Customer();
			user.setFirstname("John");
			user.setLastname("Doe");
			user.setGender("M");
			user.setMaritalstatus("Single");
			user.setCity(1);
	    	model.addAttribute("user",user );   
	    	model.addAttribute("maritalstatuses", Maritalstatus.values());
	    	return "customer/myprofile";
	    }
	    
	    @PostMapping("/customer/updateprofile") 
		   public String updateprofile( HttpServletRequest request,Model model) throws  Exception   {
		     Hashtable < String, Object > arr = new Hashtable < > ();  
		     
		     List < String > errors = new ArrayList < String > ();
		     
		     Customer user = members.findByMobile(
			      SecurityContextHolder.getContext().getAuthentication().getName());
		     
		     String fname = request.getParameter("fname");    
		     String lname = request.getParameter("lname");   
		     String email =  request.getParameter("email");      
		     String address =  request.getParameter("address");    
		     String city =  request.getParameter("city");    
		     String pincode =  request.getParameter("pincode");     
		     String gender =  request.getParameter("gender");      
		     Date dob = Date.valueOf(request.getParameter("dob"));      
 

		     String maritalstatus =  request.getParameter("maritalstatus");      
			     
		      
		     Customer obj;
			if (email.trim() .isBlank() || email == null)
		       errors.add("Email");
		     else
		     {
		        obj = members.findByEmail(email);	   
		      if (obj != null && obj.getId()!=user.getId())
		         errors.add("Email exists!");
		     } 
		      

		     if (errors.size() == 0) {  
		       obj =user; 
		       obj.setFirstname(fname);
		       obj.setLastname(lname);
		       obj.setAddress(address);
		       obj.setCity(CommonFuns.cint(city));
		       obj.setPincode(pincode);
		       obj.setGender(gender);
		       obj.setEmail(email);
		       obj.setDob(dob);
		       obj.setMaritalstatus(maritalstatus);
		       members.save(obj);
		        
		       model.addAttribute("success",  " Updated successfully!."); 
		       
		     } else
		    	 model.addAttribute("error",  "The following fields contains errors: " + errors.stream().collect(Collectors.joining(", ")));

		     return  editprofile(model);
		   }
	     
	    @PostMapping("/customer/saveloanapplication") 
	    @ResponseBody
		   public  Hashtable < String, Object > saveloanapplication( MultipartHttpServletRequest request) throws  Exception   {
		     Hashtable < String, Object > arr = new Hashtable < > ();  
		     
		     List < String > errors = new ArrayList < String > ();
		     arr.put("success",  0); 
		     Customer me = members.findByMobile(
			      SecurityContextHolder.getContext().getAuthentication().getName());
		     try {  
		    	 int id=CommonFuns.cint(CommonFuns.valueOf(request.getParameter("id"),"0"));
		         Loanapplication obj;
		         
		         int category=CommonFuns.cint(CommonFuns.valueOf(request.getParameter("category"),"0")); 
		         int submit=CommonFuns.cint(CommonFuns.valueOf(request.getParameter("submit"),"0"));
		         float annualincome=CommonFuns.cfloat(CommonFuns.valueOf(request.getParameter("annualincome"),"0"));
		         float annualdebt=CommonFuns.cfloat(CommonFuns.valueOf(request.getParameter("anualdebt"),"0"));
		         int purpose=CommonFuns.cint(CommonFuns.valueOf(request.getParameter("purpose"),"0"));
		         float loanamount=CommonFuns.cfloat(CommonFuns.valueOf(request.getParameter("loanamount"),"0"));
		         int tenure=CommonFuns.cint(CommonFuns.valueOf(request.getParameter("tenure"),"0")); 
		         int sourceofincome=CommonFuns.cint(CommonFuns.valueOf(request.getParameter("sourceofincome"),"0")) ; 
			        String incomedetails= CommonFuns.valueOf(request.getParameter("incomedetails"),""); 
		        int status=Loanstatus.Draft.acode();
		         Date applieddate=null;
		         if(submit==0)
		         { 
		        	 arr.put("message",  "Saved Successfully!"); 
		         }
		         else
		         {  
		        	 status=Loanstatus.Applied.acode();
		        	 if(category==0) errors.add("Loan Type"); 
		        	 if(sourceofincome==0) errors.add("Source of Income");
		        	 if(annualincome==0) errors.add("Annual Income");
		        	 if(annualdebt==0) errors.add("Annual Debt");
		        	 if(purpose==0) errors.add("Loan purpose");
		        	 if(loanamount==0) errors.add("Loan Amount");
		        	 if(tenure==0) errors.add("Loan Tenure"); 
		        	 if(incomedetails.split(" ").length>10) errors.add("Income details should have 10 or more words."); 
		        	 for(Categorydocuments doc:catdocuments.findByCategory(category))
				        {
				        	if(request.getFile("file"+doc.getDocument())==null || request.getFile("file"+doc.getDocument()).getSize()<=0)
				        	{
				        		if(id!=0)
				        	    {
				        			if(loandocuments.findByApplicationAndDocument(id, doc.getDocument())!=null)
				        				continue;
				        	    }
				        		 errors.add("Document '"+documents.findById(doc.getDocument()).getName()+"' required!");
				        	}
				        }
		        	 
		        	 applieddate=Date.valueOf(CommonFuns.ctm().toLocalDateTime().toLocalDate());
		        	 arr.put("message",  "Submitted Successfully!"); 
		         }
		         if(errors.size()==0)
		         {
		         if(id==0)
		        	 obj=new Loanapplication();
		         else
		        	 obj=applications.findById(id);
		         obj.setCustomer(me.getId());
		         obj.setCategory(category);
		         obj.setAnnualincome(annualincome);
		         obj.setAnualdebt(annualdebt);
		         obj.setPurpose(purpose);
		         obj.setLoanamount(loanamount);
		         obj.setTenure(tenure);   
		         obj.setInterestrate(0);  
		         obj.setApplieddate(applieddate);
		         obj.setSourceofincome(sourceofincome);
		         obj.setIncomedetails(incomedetails);
		         obj.setStatus(status);
		         applications.save(obj); 
		        for(Categorydocuments doc:catdocuments.findByCategory(category))
		        {
		        	if(request.getFile("file"+doc.getDocument())!=null && request.getFile("file"+doc.getDocument()).getSize()>0)
		        	{
		        		MultipartFile f = request.getFile("file"+doc.getDocument());
		        		Loandocuments ld=loandocuments.findByApplicationAndDocument(id,doc.getDocument());
		        		if(ld==null) ld=new Loandocuments();
		        		ld.setApplication(id);
		        	  	ld.setDocument(doc.getDocument());
		        	    ld.setFilename(f.getOriginalFilename());
		        	  	ld.setStatus(0);
		        	  	loandocuments.save(ld); 
		    		    	 String fpath = (new FileSystemResource("")).getFile().getAbsolutePath()+"\\uploads\\loandocuments\\"+ld.getId(); 
		    		    	 Files.copy(f.getInputStream(), Paths.get(fpath), StandardCopyOption.REPLACE_EXISTING); 
		        	}
		        }

			     arr.put("success",  1); 
		         }
		     }
		     catch(Exception e){
		    	 errors.add(e.getMessage()); 
		     }
		    
		    	 if (errors.size() > 0) 
		    	 arr.put("message",  "The following fields contains errors:<br/>" + errors.stream().collect(Collectors.joining("<br/>")));
		     
		     return  arr;
		   }
	    
	    
	    @GetMapping("/customer/loanrepayment")
	    public String loanrepayment(HttpServletRequest request,Model m){       
			Customer me = members.findByMobile(
		  		      SecurityContextHolder.getContext().getAuthentication().getName());
			
			 List<Hashtable < String, Object >> lst = new ArrayList<Hashtable <String, Object  >> ();  
	    	  Hashtable < String, Object > arr = new Hashtable <String, Object> ();
	    	  for( Loanapplication dc: applications.findByCustomerAndStatus(me.getId(),Loanstatus.Approved.acode()))
	    	  {
	    		  arr = new Hashtable <String, Object> (); 
				  arr.put("id", dc.getId());
	    		  arr.put("category",categories.findById( dc.getCategory()).getName());
	    		  arr.put("loanamount", dc.getLoanamount());  
	    		  arr.put("creationtime", dc.getCreationtime());
	    		  arr.put("updationtime",dc.getUpdationtime() );
	    		   lst.add(arr);
	    	  } 
			 
		    m.addAttribute("applications", lst);
	        return "customer/loanrepayment";
	    }  
	    
	    @GetMapping("/customer/viewemi/{id}")
	    public String viewemi(@PathVariable int id, HttpServletRequest request,Model m){       
		      
	    	  Loanapplication application = applications.findById(id);
	          m.addAttribute("loanapplication", application); 
	          m.addAttribute("category", categories.findById(application.getCategory()).getName());
	          m.addAttribute("loanamount",  application.getLoanamount() );
	          m.addAttribute("tenure",  application.getTenure() );
	          m.addAttribute("applieddate",  application.getApplieddate() ); 
	          m.addAttribute("interestrate",  application.getInterestrate());
	          m.addAttribute("sanctiondate",  application.getSanctiondate());  
	          List<Hashtable < String, Object >> lst = new ArrayList<Hashtable <String, Object  >> ();  
	    	  Hashtable < String, Object > arr = new Hashtable <String, Object> ();
	    	  int i=1;
	    	  float totalinterest=0;
	    	  float totalamount=0;
	    	  for( Loanemi dc: loanemi.findByLoan(id))
	    	  {
	    		  arr = new Hashtable <String, Object> (); 
				  arr.put("index", i++);
	    		  arr.put("enddate",dc.getEnddate());
	    		  arr.put("emiprincipal",String.format("%.2f",  dc.getEmiprincipal()));  
	    		  arr.put("emiinterest", String.format("%.2f", dc.getEmiinterest()));
	    		  arr.put("emi",String.format("%.2f", dc.getEmi()) );
	    		  arr.put("balanceprincipal",String.format("%.2f", dc.getBalanceprincipal() ));
	    		  arr.put("paidon",dc.getPaidon()==null?"": dc.getPaidon());
	    		  arr.put("paidamount",String.format("%.2f", dc.getPaidamount() ));
	    		  totalinterest+=dc.getEmiinterest();
	    		  totalamount+=dc.getEmi();
	    		   lst.add(arr);
	    	  } 
	    	  m.addAttribute("emis",lst);
	    	  m.addAttribute("totalinterest",totalinterest);
	    	  m.addAttribute("totalamount",totalamount);
		   
	     
	    	  return "customer/viewemi";
	    }  
 
}