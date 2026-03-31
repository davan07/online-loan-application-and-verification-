package com.project.olaav.controller;
 
 
import com.project.olaav.CommonFuns;
import com.project.olaav.LoginTypes; 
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
import java.sql.Date;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody; 

@Controller
public class HomeController { 
	
 
	 
	@Autowired 
	private LoginsService memberService;   
    @Resource    private CitiesRepository                cities; 
    @Resource    private StateRepository                 states;  
    @Resource    private CategoryRepository     categories;  
    @Resource    private ContactusRepository contactus;  
    @Resource    private CallbackrequestsRepository      callbackrequests; 
    @Resource    private LoandocumentsRepository      loandocuments; 
    
	@PersistenceContext
    private EntityManager em; 
	 
	 @GetMapping("/home")
	    public String home(Model m){     
		     
	        return "index";
	    }  
	 
	 @GetMapping("/home/about")
	    public String about(Model m){     
		     
	        return "about";
	    }  
	  
	 @GetMapping("/home/contact")
	    public String contact(Model m){      
	        return "contact";
	    }  
	  
	 @GetMapping("/home/services")
	    public String services(Model m){      
	        return "services";
	    }  
	 @GetMapping("/home/elements")
	    public String elements(Model m){      
	        return "elements";
	    }  
	  
	 @PostMapping("/home/savecontactus") 
	    @ResponseBody
		   public Hashtable < String, Object > savecontactus( HttpServletRequest request,Model model)   {
		 Hashtable < String, Object > arr = new Hashtable < > ();  

		     String fullname = request.getParameter("name");       
		     String email =  request.getParameter("email");    
		     String mobile =  request.getParameter("mobile");       
		     String subject =  request.getParameter("subject");    
		     String message =  request.getParameter("message");    
		      
		     List < String > errors = new ArrayList < String > ();  
		     
		     
		     
		     if (email.trim() .isBlank() || email == null)
			       errors.add("Email");
			     
		     if (  fullname == null || fullname.trim().isBlank()) errors.add("Full name");
		     if (  mobile == null || mobile.trim().isBlank()) errors.add("Mobile");
		     if (  subject == null || message.trim().isBlank()) errors.add("Subject");
		     if (  message == null || message.trim().isBlank()) errors.add("Message");
		     
		     arr.put("success",  0); 
		     if (errors.size() == 0) {   
		       Contactus u=new Contactus(); 
		       u.setName(fullname); 
		       u.setEmail(email);  
		       u.setMobile(mobile);
		       u.setSubject(subject);
		       u.setMessage(message);
		       u.setCreationtime(CommonFuns.ctm());
		       contactus.save(u); 
		       
		    	   arr.put("success",  1); 
			       arr.put("message",  " Submitted successfully!.");   
		     } else
		    	 arr.put("message",  "The following fields contains errors: " + errors.stream().collect(Collectors.joining(", ")));

		     return  arr;
		   }
	  
	    
		   
	 

		   @PostMapping("/home/savecallrequest") 
		    @ResponseBody
			   public Hashtable < String, Object > savecallrequest( HttpServletRequest request,Model model)   {
			 Hashtable < String, Object > arr = new Hashtable < > ();  

			     String fullname = request.getParameter("name");       
			     String email =  request.getParameter("email");    
			     String mobile =  request.getParameter("mobile");     
			 	 Admin user = memberService.findByUsername(
			  		      SecurityContextHolder.getContext().getAuthentication().getName()); 
			     
			     
			     List < String > errors = new ArrayList < String > ();  
			     
			     
			     
			     if (email.trim() .isBlank() || email == null)
				       errors.add("Email");
				     
			     if (  fullname == null || fullname.trim().isBlank()) errors.add("Full name");
			     if (  mobile == null || mobile.trim().isBlank()) errors.add("Mobile"); 
			     if (  email == null || email.trim().isBlank()) errors.add("Email"); 
			     
			     arr.put("success",  0); 
			     if (errors.size() == 0) {   
			    	 Callbackrequests u=new Callbackrequests(); 
			       u.setName(fullname); 
			       u.setEmail(email);  
			       u.setMobile(mobile); 
		    	   u.setUser(0);
			       if(user!=null)
			    	   u.setUser(user.getId());
			       u.setCreationtime(CommonFuns.ctm());
			       callbackrequests.save(u); 
			       
			    	   arr.put("success",  1); 
				       arr.put("message",  " Submitted successfully!.");   
			     } else
			    	 arr.put("message",  "The following fields contains errors: " + errors.stream().collect(Collectors.joining(", ")));

			     return  arr;
			   }
		  
		    
			  
		   @GetMapping("/home/viewloandocument/{id}") 
		   @ResponseBody
		   public ResponseEntity<InputStreamResource> viewloandocument(@PathVariable("id") int id,HttpServletResponse response) throws Exception
		   	{ 
		   	    
		   	     Loandocuments obj = loandocuments.findById(id);
		   	   String fpath = (new FileSystemResource("")).getFile().getAbsolutePath()+"\\uploads\\loandocuments\\"; 
		   	    
		   	   InputStreamResource file=  new InputStreamResource(new FileInputStream(new File(fpath+id)));
		   	   return ResponseEntity.ok()
		   			   .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename="+obj.getFilename())
		   			   .body(file); 
		   	} 
		 
		 
	
}