package  com.project.olaav.controller;

    
import com.project.olaav.CommonFuns;
import com.project.olaav.LoginTypes;
import  com.project.olaav.entity.*;
import  com.project.olaav.repository.*;  
import  com.project.olaav.service.LoginsService;

import jakarta.annotation.Resource;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
 
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;  
import org.springframework.security.web.context.SecurityContextRepository;

@Controller
public class AccountController {

	@Autowired     private LoginsService userService; 
    @Resource    private AdminRepository logins;     

    @Resource    private CustomerRepository members;  
    
    @GetMapping("/")
    public String index(Authentication auth)
    {  
    return "redirect:/home";
    }
    
	 @GetMapping("/login/customer")
	    public String customerlogin(Model model,Authentication auth){  
		 //userService.changeUserPassword(logins.findByEmail("test2@gmail.com"), "Test@123");
		    if(auth!=null)
			    if(auth.isAuthenticated())
			    {
			    	if(!auth.getAuthorities().isEmpty())
			    	{
			    		for(LoginTypes l:LoginTypes.values())
			    		if(auth.getAuthorities().contains(new SimpleGrantedAuthority(l.toString())))
			              	return "redirect:/"+l.toString().toLowerCase()+"/dashboard"; 
			    	}
			    }
		     
	        return  "customerlogin";
	    }  
	 
	 
    
	 @GetMapping("/login/{type}")
	    public String login(@PathVariable String type,Model model,Authentication auth){  
		 //userService.changeUserPassword(logins.findByEmail("test2@gmail.com"), "Test@123");
		    if(auth!=null)
			    if(auth.isAuthenticated())
			    {
			    	if(!auth.getAuthorities().isEmpty())
			    	{
			    		for(LoginTypes l:LoginTypes.values())
			    		if(auth.getAuthorities().contains(new SimpleGrantedAuthority(l.toString())))
			              	return "redirect:/"+l.toString().toLowerCase()+"/dashboard"; 
			    	}
			    }
		    model.addAttribute("type", type); 
		    model.addAttribute("title", type.substring(0, 1).toUpperCase() + type.substring(1)); 
	        return  "login";
	    }  
	 
	 
	 
	 
	 
	  @PostMapping("/home/uloginauth")
	   public String uloginauth(HttpServletRequest request, HttpServletResponse response)
	   {
		   	 String userName=request.getParameter("username");
	    	 String password=request.getParameter("password"); 
	    	 String type=request.getParameter("type"); 
	    	 
	    	 Admin userDetails = userService.findByUsername(userName); 
	    	 boolean error=false;
	    	 if(userDetails!=null && userDetails.getStatus()==1)
	    	 {
	         if(userService.checkIfValidOldPassword(userDetails, password))
	         {  
				  	  	 	
	              Authentication auth = new UsernamePasswordAuthenticationToken (userDetails.getEmail (),userDetails.getPassword (),userService.getAuthorities(userDetails.getType()));
	               
	              SecurityContext currentContext = SecurityContextHolder.getContext();
			      currentContext.setAuthentication(auth);
			      securityContextRepository.saveContext(currentContext, request, response);
			      request.getSession().setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, currentContext);
	              return "redirect:/"+type.toLowerCase()+"/dashboard"; 
	         }
	         else
	            error=true;
	         }
	         else
		            error=true;
	       if(error)
	       { 
	    		   return "redirect:/login/"+type.toLowerCase()+"?error=1";  
	       }
	       return "redirect:/"; 
	   }
	 
		 @GetMapping("/userlogout")
		    public String logout(Model model,Authentication auth,HttpServletRequest request, HttpServletResponse response) throws ServletException{  
			 
			    Admin currUser = userService.findByUsername(auth.getName()); // some of DAO or Service...
			    HttpSession session = request.getSession(false);
	    	    if (session != null) {
	    	        session.invalidate();
	    	    }
	    	    SecurityContextHolder.clearContext();   
			    for (Cookie cookie : request.getCookies()) {
                   String cookieName = cookie.getName();
                   Cookie cookieToDelete = new Cookie(cookieName, null);
                   cookieToDelete.setMaxAge(0);
                   response.addCookie(cookieToDelete);
               } 
			    request.logout();
			 return "redirect:/login/"+currUser.getType().toLowerCase()+"?logout=1";  
		    }  
		 
		 
		 
		  @PostMapping("/home/sendotp")
		  @ResponseBody
		  public Map < String, Object > sendotp( HttpServletRequest request) {
			   Map < String, Object > arr = new HashMap < > ();
			    arr.put("success", 0);
			    try {
			    String mobile=request.getParameter("mobile");
			    if(CommonFuns.isValidMobile(mobile))
			      {
			    	Customer u=members.findByMobile(mobile);
			    	if(u==null)
			    	{
			    	    u=new Customer();
			    	    u.setMobile(mobile);
			    	    u.setStatus(1);
			    	}
			    	    u.setOtp(CommonFuns.generateOTP());
			    		members.save(u);
			    		  arr.put("success",1);
			    		  arr.put("message", "OTP sent");
			    	 
				      
			      }
			      else
			    	  throw new Exception("Invalid Mobile!");
			    }
			    catch(Exception e)
			    {
			    	arr.put("message", e.getMessage());
			    }
			    return arr;
		  }
		  
		  
		  @PostMapping("/home/verifyotp")
		  @ResponseBody
		  public Map < String, Object > verifyotp( HttpServletRequest request, HttpServletResponse response) {
			   Map < String, Object > arr = new HashMap < > ();
			    arr.put("success", 0);
			    try {
			    String mobile=request.getParameter("mobile");
			    String otp=request.getParameter("otp");
			    if(CommonFuns.isValidMobile(mobile))
			      {
			    	Customer u=members.findByMobile(mobile);
			    	if(u!=null)
			    	{
			    		 if(u.getStatus()==0)
			    		 		arr.put("message", "Account Blocked from login please contact ADMIN!");
			    		else  if(u.getOtp().compareTo(otp)==0)
			    		  {
			    			  loggedin(   request,   response,  u);
			    			  arr.put("success",1);
				    		  arr.put("message", "Login Success");
			    		  }
			    		  else
					    	  throw new Exception("Invalid OTP!"); 
			    	}
				      else
				    	  throw new Exception("Mobile not registered!");
			      }
			      else
			    	  throw new Exception("Invalid Mobile!");
			    }
			    catch(Exception e)
			    {
			    	arr.put("message", e.getMessage());
			    }
			    return arr;
		  }
		  final SecurityContextRepository securityContextRepository = new HttpSessionSecurityContextRepository();
		  
		  
		  private void loggedin( HttpServletRequest request, HttpServletResponse response,Customer userDetails)
		  {
			  Authentication auth = new UsernamePasswordAuthenticationToken (userDetails.getMobile(),userDetails.getOtp(),userService.getAuthorities("CUSTOMER"));
		      
		      
		      SecurityContext currentContext = SecurityContextHolder.getContext();
		      currentContext.setAuthentication(auth);
		      securityContextRepository.saveContext(currentContext, request, response);

		      // Save the security context to the repo (This adds it to the HTTP session)
		     
		      
		      request.getSession().setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, SecurityContextHolder.getContext());

		    
		  }
	    
}
