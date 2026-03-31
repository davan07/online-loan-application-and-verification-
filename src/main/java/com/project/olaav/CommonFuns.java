package com.project.olaav; 
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.nio.charset.Charset;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp; 

public class CommonFuns {
	
	 
	public static String Formatdt(Date s)
	{
		return   (new SimpleDateFormat("dd-MM-yyyy")).format(s);
	}
	
	
	public static String Formatdt(Timestamp s)
	{
		return   (new SimpleDateFormat("MMM dd,yyyy hh:mm a")).format(s);
	}
	
	public static int cint(String s)
	{
		return Integer.parseInt(s);
	} 
	public static Timestamp ctm()
	{
		return Timestamp.valueOf(LocalDateTime.now());
	}
	
	public static Timestamp toTimestamp(String s)
	{
		if ( s.contains(":") ) {
		    s += ":00";
		}
		return  Timestamp.valueOf(s.replace("T", " "));
	}
	public static float cfloat(String s)
	{
		return Float.parseFloat(s);
	} 
 
	public static Time toTime(String tm)
	{
       if(tm.length()==5)
    	   tm=tm+":00";
		return Time.valueOf(tm);
	}
	
	public static Date toDate(String tm)
	{ 
		return Date.valueOf(tm);
	}
	
	public static String fromTime(Time tm)
	{
      return tm.toLocalTime().format(DateTimeFormatter.ofPattern("hh:mm a"));
	}


	public static Double cdouble(String str) { 
		return Double.valueOf(str);
	}
	
	public static String formatfloat(float f)
	{
		return String.format("%.2f", f);
	}
	
	public static String encode64(String str)
	{
		byte[] encodedBytes = Base64.getEncoder().encode(str.getBytes());
		return new String(encodedBytes);
	}
	
	public static String decode64(String str)
	{
		byte[] decodedBytes  = Base64.getDecoder().decode(str.getBytes());
		return new String(decodedBytes);
	}
	
	public static String generatePassword() {
	    String AlphaNumericString = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@!#$%&";
	    int n=8; 
	    Random rand = new Random();
	    StringBuffer ra = new StringBuffer();  
	    while(n>0) 
	    {
	         ra.append(AlphaNumericString.charAt(rand.nextInt(AlphaNumericString.length())));
	         n--;  
	    }
	         // returning the resultant string
	    return ra.toString();
	}
	public static boolean isValidMobile(String phone)
	{
	String regex = "\\d{10}";
    //Matching the given phone number with regular expression
    boolean result = phone.matches(regex);
     return result;
	}
	
	 
	public static String generateOTP()
	{ 
		
		Random rand = new Random();
		return (rand.nextInt(999999 - 100001 + 1) + 100001) +"";
	}
	
	public static String valueOf(String val,String deft)
	{
		if(val==null ||  val.isBlank() || val.isEmpty()) return deft;
		return val;
 	}
}
