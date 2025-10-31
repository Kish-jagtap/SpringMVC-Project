package com.mvcpattern;

//import javax.servlet.http.HttpServletRequest;

//import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;

//import jakarta.servlet.http.HttpServletRequest;

@Controller
public class MyController {
@ResponseBody
@GetMapping("/helloPage")
public ModelAndView openHelloPage()
{
	System.out.println("openHelloPage()methodeexecuted");
	ModelAndView mav=new ModelAndView();
	mav.setViewName("hello");
	return mav;
}

@GetMapping("/aboutUs")
public String openAboutUspage()
{
	return "about-us";
}

@GetMapping("/myForm")
public String openMyFormPage()
{
	return "my-form";
}

  //First Type
//@PostMapping("/submitForm")
//public String handleMyForm(HttpServletRequest req)
//{
//	String myname=req.getParameter("name");
//	String myemail=req.getParameter("email");
//	String myphno=req.getParameter("phno");
//	
//	System.out.println("Name:"+myname);
//	System.out.println("Email id:"+myemail);
//	System.out.println("Phone No:"+myphno);
//	
//	return "profile";
//}

  //Second Type
//@PostMapping("/submitForm")
//public String handleMyForm(
//		@RequestParam("name")String myname,
//		@RequestParam("email")String myemail,
//		@RequestParam("phno")String myphno,
//		Model model
//		)
//{
//	System.out.println("Name:"+myname);
//	System.out.println("Email Id:"+myemail);
//	System.out.println("Phone No:"+myphno);
//	
//	model.addAttribute("model_name",myname);
//	model.addAttribute("model_email",myemail);
//	model.addAttribute("model_phno",myphno);
//	
//	return "profile";
//}

  //Third Type
//@PostMapping("/submitForm")
//public String handleMyForm(
//		@RequestParam("name")String myname,
//		@RequestParam("email")String myemail,
//		@RequestParam("phno")String myphno,
//		Model model
//		)
//{
//	System.out.println("Name:"+myname);
//	System.out.println("Email Id:"+myemail);
//	System.out.println("Phone No:"+myphno);
//	
//	User user=new User();
//	user.setName(myname);
//	user.setEmail(myemail);
//	user.setPhno(myphno);
//	
//	model.addAttribute("model_name", user);
//	model.addAttribute("model_email", user);
//	model.addAttribute("model_phno", user);
//	
//	return "profile";
//}

//Fourth Type
@PostMapping("/submitForm")
public String handleMyForm(@ModelAttribute User user)
{
	System.out.println("Name:"+user.getName());
	System.out.println("Email Id:"+user.getEmail());
	System.out.println("Phone No:"+user.getPhno());
	
	return "profile";
}
}
