package com.project.olaav.controller;
 
 
import com.project.olaav.Loanstatus;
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
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Hashtable;
import java.util.List;
import java.util.Optional;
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
public class AdminController { 
	
 
	 
	@Autowired 
	private LoginsService adminService;  
	  
    @Resource    private CustomerRepository members;  
    @Resource    private AdminRepository admins;  
    @Resource    private SettingsRepository settings;   
    @Resource    private CitiesRepository                cities; 
    @Resource    private CallbackrequestsRepository      callbackrequests;  
    @Resource    private StateRepository                 states;  
    @Resource    private CategoryRepository     categories;     
    @Resource    private CategorydocumentsRepository     catdocuments;    
    @Resource    private DocumentRepository     documents;     
    @Resource    private PurposeofloanRepository     purposeofloans;    
    @Resource    private ContactusRepository contactus;   
    @Resource    private    SourceofincomeRepository sourceofincome;
	 
	 
	 @GetMapping("/admin/dashboard")
	    public String dashboard(Model m){     
		 
		 List<Hashtable<String,Object>> lst = new ArrayList<>(); 
		    
		    m.addAttribute("callbackrequests", callbackrequests.findByStatus(0, Sort.by("id").ascending()));  
	        return "admin/dashboard";
	    }  
	 
	   
	 @GetMapping("/admin/contactus")
	    public String contactus(Model m){      
		    m.addAttribute("contactus", contactus.findAll());
	        return "admin/contactus";
	    } 
	 
	 
	 
	 @GetMapping("/admin/categories")
	    public String categories(Model m){       
		   m.addAttribute("documents", documents.findAll());
	        return "admin/categories";
	    } 
	 
	 
	 @GetMapping("/admin/documents")
	    public String documents(Model m){       
	        return "admin/documents";
	    } 
	 
	 @GetMapping("/admin/purposeofloan")
	    public String purposeofloan(Model m){       
	        return "admin/purposeofloan";
	    } 
	 
	 @GetMapping("/admin/sourceofincome")
	    public String sourceofincome(Model m){       
	        return "admin/sourceofincome";
	    } 
	 
	 
	 @GetMapping("/admin/users")
	    public String users(Model m){  
		 
		 
		 List<Admin> objs = admins.findAll( ); 
		 
		  m.addAttribute("users",objs); 
	        return "admin/users";
	    } 


	 
	    @PostMapping("/admin/sourceofincome")
		 @ResponseBody
			public Hashtable<String,Object>  sourceofincome(HttpServletRequest request)
			{
				Hashtable<String,Object> arr=new Hashtable<String,Object>();
				String action=request.getParameter("action");
				arr.put("success", 0);
				Sourceofincome cobj;
				String name,details;
				float interestrate,loanlimitonincome;
				int id,status;
				switch(action)
				{
				case "readall":
					arr.put("success", 1);
					arr.put("data", sourceofincome.findAll());
					break;
				case "read":			
					 id=Integer.parseInt(request.getParameter("id"));
					cobj= sourceofincome.findById(id);
					if(cobj==null)
					{
						arr.put("success", 0);
						arr.put("message", "Not Exists!");
					}
					else
					{
						arr.put("success", 1);
					   arr.put("data",cobj); 
					}
					break;
				    case "add":
				    	name=request.getParameter("name"); 
				    	details=request.getParameter("details");  
				    	if(name!="")
				    	{
				    		if(sourceofincome.findByName(name)==null)
				    		{
				    		cobj=new Sourceofincome();
				    		cobj.setName(name); 
				    		cobj.setDescription(details); 
				    		sourceofincome.save(cobj);
							 

				    		arr.put("success", 1);
				    		arr.put("message", "Saved Successfully!");
				    		}
				    		else
				    			arr.put("message", "Name already Exists!"); 
				    	}
				    	else
				    	  arr.put("message", "Name required!");
					break;
				    case "edit":
				    	id=Integer.parseInt(request.getParameter("id"));
				    	name=request.getParameter("name"); 
				    	details=request.getParameter("details");  
				    	status=CommonFuns.cint(request.getParameter("status"));
				    	  cobj= sourceofincome.findById(id);
						  
						if(cobj==null)
						{
							arr.put("success", 0);
							arr.put("message", "Not Exists!");
						}
						else
						{
							if(name!="")
					    	{
							cobj=sourceofincome.findByName(name);
							if(cobj==null || cobj.getId()==id)
							{
								cobj= sourceofincome.findById(id);
							cobj.setName(name); 
				    		cobj.setName(name); 
				    		cobj.setDescription(details); 
							sourceofincome.save(cobj);
						 
							arr.put("success", 1);
							arr.put("message", "Saved Successfully!");
							}
							else
								arr.put("message", "Name already Exists!");
					    	}
							else
						    	  arr.put("message", "Name required!");
						}
				    	break;
				    case "delete":
				    	id=Integer.parseInt(request.getParameter("id"));
				    	cobj = sourceofincome.findById(id);
						if(cobj==null)
						{
							arr.put("success", 0);
							arr.put("message", "Not Exists!");
						}
						else
						{
							sourceofincome.delete(cobj);
							arr.put("success", 1);
							arr.put("message", "Deleted Successfully!");
						}
				    	break;
				   
				}
				return arr;
			}
	 
	 
 @PostMapping("/admin/category")
	 @ResponseBody
		public Hashtable<String,Object>  categories(HttpServletRequest request)
		{
			Hashtable<String,Object> arr=new Hashtable<String,Object>();
			String action=request.getParameter("action");
			arr.put("success", 0);
			Category cobj;
			String name,details;
			float interestrate,loanlimitonincome;
			int id,status;
			switch(action)
			{
			case "readall":
				arr.put("success", 1);
				arr.put("data", categories.findAll());
				break;
			case "read":			
				 id=Integer.parseInt(request.getParameter("id"));
				cobj= categories.findById(id);
				if(cobj==null)
				{
					arr.put("success", 0);
					arr.put("message", "Not Exists!");
				}
				else
				{
					arr.put("success", 1);
				   arr.put("data",cobj);
				   arr.put("documents",catdocuments.findByCategory(id));
				}
				break;
			    case "add":
			    	name=request.getParameter("name"); 
			    	details=request.getParameter("details"); 
			    	interestrate=CommonFuns.cfloat(request.getParameter("interestrate"));
			    	loanlimitonincome=CommonFuns.cfloat(request.getParameter("loanlimitonincome"));
			    	if(name!="")
			    	{
			    		if(categories.findByName(name)==null)
			    		{
			    		cobj=new Category();
			    		cobj.setName(name); 
			    		cobj.setDescription(details);
			    		cobj.setInterestrate(interestrate);
			    		cobj.setLoanlimitonincome(loanlimitonincome);
			    		cobj.setStatus(1);
			    		categories.save(cobj);
						for(String s:request.getParameterValues("documents[]"))
	 		    		{
	 		    			Categorydocuments fobj = new Categorydocuments();
	 		    			fobj.setDocument(CommonFuns.cint(s));
	 		    			fobj.setCategory  (cobj.getId()); 
	 		    			catdocuments.save(fobj);
	 		    		}

			    		arr.put("success", 1);
			    		arr.put("message", "Saved Successfully!");
			    		}
			    		else
			    			arr.put("message", "Name already Exists!"); 
			    	}
			    	else
			    	  arr.put("message", "Name required!");
				break;
			    case "edit":
			    	id=Integer.parseInt(request.getParameter("id"));
			    	name=request.getParameter("name"); 
			    	details=request.getParameter("details"); 
			    	interestrate=CommonFuns.cfloat(request.getParameter("interestrate"));
			    	loanlimitonincome=CommonFuns.cfloat(request.getParameter("loanlimitonincome"));
			    	status=CommonFuns.cint(request.getParameter("status"));
			    	  cobj= categories.findById(id);
					  
					if(cobj==null)
					{
						arr.put("success", 0);
						arr.put("message", "Not Exists!");
					}
					else
					{
						if(name!="")
				    	{
						cobj=categories.findByName(name);
						if(cobj==null || cobj.getId()==id)
						{
							cobj= categories.findById(id);
						cobj.setName(name); 
			    		cobj.setName(name); 
			    		cobj.setDescription(details);
			    		cobj.setInterestrate(interestrate);
			    		cobj.setLoanlimitonincome(loanlimitonincome);
			    		cobj.setStatus(status);
						categories.save(cobj);
							catdocuments.deleteAll(catdocuments.findByCategory(id));
					  for(String s:request.getParameterValues("documents[]"))
	 		    		{
	 		    			Categorydocuments fobj = new Categorydocuments();
	 		    			fobj.setDocument(CommonFuns.cint(s));
	 		    			fobj.setCategory  (cobj.getId()); 
	 		    			catdocuments.save(fobj);
	 		    		}
						arr.put("success", 1);
						arr.put("message", "Saved Successfully!");
						}
						else
							arr.put("message", "Name already Exists!");
				    	}
						else
					    	  arr.put("message", "Name required!");
					}
			    	break;
			    case "delete":
			    	id=Integer.parseInt(request.getParameter("id"));
			    	cobj= categories.findById(id);
					if(cobj==null)
					{
						arr.put("success", 0);
						arr.put("message", "Not Exists!");
					}
					else
					{
						catdocuments.deleteAll(catdocuments.findByCategory(id));
						categories.delete(cobj);
						arr.put("success", 1);
						arr.put("message", "Deleted Successfully!");
					}
			    	break;
			   
			}
			return arr;
		}
	  
 @PostMapping("/admin/document")
 @ResponseBody
	public Hashtable<String,Object>  documents(HttpServletRequest request)
	{
		Hashtable<String,Object> arr=new Hashtable<String,Object>();
		String action=request.getParameter("action");
		arr.put("success", 0);
		Document cobj;
		String name,details; 
		int id;
		switch(action)
		{
		case "readall":
			arr.put("success", 1);
			arr.put("data", documents.findAll());
			break;
		case "read":			
			 id=Integer.parseInt(request.getParameter("id"));
			cobj= documents.findById(id);
			if(cobj==null)
			{
				arr.put("success", 0);
				arr.put("message", "Not Exists!");
			}
			else
			{
				arr.put("success", 1);
			   arr.put("data",cobj);
			}
			break;
		    case "add":
		    	name=request.getParameter("name"); 
		    	details=request.getParameter("details");  
		    	if(name!="")
		    	{
		    		if(documents.findByName(name)==null)
		    		{
		    		cobj=new Document();
		    		cobj.setName(name); 
		    		cobj.setDescription(details); 
		    		documents.save(cobj);
		    		arr.put("success", 1);
		    		arr.put("message", "Saved Successfully!");
		    		}
		    		else
		    			arr.put("message", "Name already Exists!"); 
		    	}
		    	else
		    	  arr.put("message", "Name required!");
			break;
		    case "edit":
		    	id=Integer.parseInt(request.getParameter("id"));
		    	name=request.getParameter("name"); 
		    	details=request.getParameter("details");  
		    	  cobj= documents.findById(id);
				if(cobj==null)
				{
					arr.put("success", 0);
					arr.put("message", "Not Exists!");
				}
				else
				{
					if(name!="")
			    	{
					cobj=documents.findByName(name);
					if(cobj==null || cobj.getId()==id)
					{
						cobj= documents.findById(id);
					cobj.setName(name);  
		    		cobj.setDescription(details); 
					documents.save(cobj);
					arr.put("success", 1);
					arr.put("message", "Saved Successfully!");
					}
					else
						arr.put("message", "Name already Exists!");
			    	}
					else
				    	  arr.put("message", "Name required!");
				}
		    	break;
		    case "delete":
		    	id=Integer.parseInt(request.getParameter("id"));
		    	cobj= documents.findById(id);
				if(cobj==null)
				{
					arr.put("success", 0);
					arr.put("message", "Not Exists!");
				}
				else
				{
					documents.delete(cobj);
					arr.put("success", 1);
					arr.put("message", "Deleted Successfully!");
				}
		    	break;
		   
		}
		return arr;
	}
 
 @PostMapping("/admin/purposeofloan")
 @ResponseBody
	public Hashtable<String,Object>  purposeofloans(HttpServletRequest request)
	{
		Hashtable<String,Object> arr=new Hashtable<String,Object>();
		String action=request.getParameter("action");
		arr.put("success", 0);
		Purposeofloan cobj;
		String name,details; 
		int id;
		switch(action)
		{
		case "readall":
			arr.put("success", 1);
			arr.put("data", purposeofloans.findAll());
			break;
		case "read":			
			 id=Integer.parseInt(request.getParameter("id"));
			cobj= purposeofloans.findById(id);
			if(cobj==null)
			{
				arr.put("success", 0);
				arr.put("message", "Not Exists!");
			}
			else
			{
				arr.put("success", 1);
			   arr.put("data",cobj);
			}
			break;
		    case "add":
		    	name=request.getParameter("name"); 
		    	details=request.getParameter("details");  
		    	if(name!="")
		    	{
		    		if(purposeofloans.findByName(name)==null)
		    		{
		    		cobj=new Purposeofloan();
		    		cobj.setName(name); 
		    		cobj.setDescription(details); 
		    		purposeofloans.save(cobj);
		    		arr.put("success", 1);
		    		arr.put("message", "Saved Successfully!");
		    		}
		    		else
		    			arr.put("message", "Name already Exists!"); 
		    	}
		    	else
		    	  arr.put("message", "Name required!");
			break;
		    case "edit":
		    	id=Integer.parseInt(request.getParameter("id"));
		    	name=request.getParameter("name"); 
		    	details=request.getParameter("details");  
		    	  cobj= purposeofloans.findById(id);
				if(cobj==null)
				{
					arr.put("success", 0);
					arr.put("message", "Not Exists!");
				}
				else
				{
					if(name!="")
			    	{
					cobj=purposeofloans.findByName(name);
					if(cobj==null || cobj.getId()==id)
					{
						cobj= purposeofloans.findById(id);
					cobj.setName(name);  
		    		cobj.setDescription(details); 
					purposeofloans.save(cobj);
					arr.put("success", 1);
					arr.put("message", "Saved Successfully!");
					}
					else
						arr.put("message", "Name already Exists!");
			    	}
					else
				    	  arr.put("message", "Name required!");
				}
		    	break;
		    case "delete":
		    	id=Integer.parseInt(request.getParameter("id"));
		    	cobj= purposeofloans.findById(id);
				if(cobj==null)
				{
					arr.put("success", 0);
					arr.put("message", "Not Exists!");
				}
				else
				{
					purposeofloans.delete(cobj);
					arr.put("success", 1);
					arr.put("message", "Deleted Successfully!");
				}
		    	break;
		   
		}
		return arr;
	}
	 
		 @GetMapping({"/admin/usersadd","/admin/usersadd/{isclient}"})
	    public String usersadd(@PathVariable Optional<Integer> isclient,Model m){   
		  
		   m.addAttribute("isclient",isclient.orElse(0)); 
			 
		   m.addAttribute("types",LoginTypes.values());
		  
	        return "admin/usersadd";
	    } 
	 
	 @GetMapping({"/admin/usersedit/{id}","/admin/usersedit/{id}/{isclient}"})
	    public String usersedit(@PathVariable int id,@PathVariable Optional<Integer> isclient,Model m){       
			m.addAttribute("user", admins.findById(id));   
			 m.addAttribute("types",LoginTypes.values());
			   m.addAttribute("isclient",isclient.orElse(0)); 
	        return "admin/usersedit";
	    } 
	 
 
	 
	 
	 
	 
	 @GetMapping("/admin/processcallrequest/{id}")
	    public String processcallrequest(@PathVariable int id,Model m){ 
		    Callbackrequests obj=callbackrequests.findById(id); 
		    obj.setStatus(1);
		    callbackrequests.save(obj);
	        return "redirect:/admin/dashboard";
	    }  
	 
	 
	 

	    
	    @GetMapping("/admin/settings") 
	    public String settings(Model model){ 
	    	for(Setting s:settings.findAll())
	    	   model.addAttribute(s.getSkey(),s);
	        return "admin/settings";
	    } 
	    
	    @PostMapping("/admin/updatesettings")  
		 @ResponseBody
	    public  Hashtable < String, Object > updatesettings(HttpServletRequest request,Model model){ 
	    	Hashtable < String, Object > arr = new Hashtable < > ();
			 
			arr.put("success",  1); 
			try {
			    for(String s:request.getParameterMap().keySet())
			    {
			    	Setting st=settings.findBySkey(s);
			    	if(st!=null)
			    	{
			    		st.setSval(request.getParameter(s));
			    		st.setUpdationdate(CommonFuns.ctm());
			    		settings.save(st);
			    	}
			    }
			    arr.put("html",  " Changed Successfully! ");
			}
			catch(Exception e)
			{
				arr.put("success",  0);
				arr.put("html",  "Error in changing!");
			}
			return arr;
	    }
	    
	    @PostMapping("/admin/users")
		 @ResponseBody
		 	public Hashtable<String,Object>  users(HttpServletRequest  request) throws IOException
		 	{
		 		Hashtable<String,Object> arr=new Hashtable<String,Object>();
		 		String action=request.getParameter("action");
		 		arr.put("success", 0);
		 		Admin cobj;
		 		String type,name ,email,mobile,password;  
		 		int id;
		 		int status;
		 		try {
		 		switch(action)
		 		{
		 		case "readall":
		 			arr.put("success", 1);
		 			arr.put("data", members.findAll());
		 			break;
		 		case "read":			
		 			 id=Integer.parseInt(request.getParameter("id"));
		 			cobj= admins.findById(id);
		 			if(cobj==null)
		 			{
		 				arr.put("success", 0);
		 				arr.put("message", "Not Exists!");
		 			}
		 			else
		 			{
		 				arr.put("success", 1);
		 			   arr.put("data",cobj);
		 			}
		 			break;
		 		    case "add":
		 		    	name=request.getParameter("name");   
		 		    	email=request.getParameter("email");  
		 		    	mobile=request.getParameter("mobile");  
		 		    	password=request.getParameter("password");  
		 		    	type=request.getParameter("type");   

	 		    		if(!adminService.validation_Password(password))
	 		    		      throw new Exception("Invalid Password!! Please follow password policies");
	 		    		
		 		    	
		 		    		cobj=new Admin();
		 		    		cobj.setType(type);
		 		    		cobj.setName( name);  
		 		    	    cobj.setEmail(email);
		 		    	    cobj.setMobile(mobile); 
		 		    	    cobj.setStatus(1);
		 		    	    cobj.setPassword(password);
		 		    	   admins.save(cobj);
		 		    		
	 		    	        adminService.changeUserPassword(cobj, password);
		 		    		 

		 		    		arr.put("success", 1);
		 		    		arr.put("message", "Saved Successfully!");
		 		    	 
		 			break;
		 		    case "edit":
		 		    	id=Integer.parseInt(request.getParameter("id"));
		 		    	name=request.getParameter("name");   
		 		    	mobile=request.getParameter("mobile");  
		 		    	status=CommonFuns.cint(request.getParameter("status"));
		 		    	password=request.getParameter("password");  
		 		    	 
		 		    	
		 		    	if(password!=null && !password.isBlank())
	 		    		  if(!adminService.validation_Password(password))
	 		    		      throw new Exception("Invalid Password!! Please follow password policies");
		 		    	
		 						cobj= admins.findById(id);
			 		    		cobj.setName(name);  
			 		    	    cobj.setMobile(mobile); 
			 		    	    cobj.setStatus(status);
			 		    	   admins.save(cobj);
			 		    	    if(password!=null && !password.isBlank())
			 		    	        adminService.changeUserPassword(cobj, password);
			 		    	
			 		    		 
		 					arr.put("success", 1);
		 					arr.put("message", "Saved Successfully!");
		 					 
		 			    	 
		 		    	break;
		 		    case "delete":
		 		    	id=Integer.parseInt(request.getParameter("id"));
		 		    	cobj= admins.findById(id);
						if(cobj==null)
						{
							arr.put("success", 0);
							arr.put("message", "Not Exists!");
						}
						else
						{
							admins.delete(cobj);
							arr.put("success", 1);
							arr.put("message", "Deleted Successfully!");
						}
		 		    	break;
		 		     
		 		}
		 		}
		 		catch(Exception e)
		 		{ 
						arr.put("success", 0);
						if( e.getMessage().contains("Duplicate"))
							arr.put("message", "Duplicate Email/Mobile");
						else
						arr.put("message", e.getMessage());
		 		}
		 		return arr;
		 	}
	    
		  
		 
}