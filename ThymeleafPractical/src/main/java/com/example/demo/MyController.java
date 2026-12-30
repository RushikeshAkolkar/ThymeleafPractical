package com.example.demo;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class MyController {
	
	@RequestMapping(value="/about",method=RequestMethod.GET)
	public String about(Model model)
	{
		System.out.println("Inside about handler");
		model.addAttribute("name","Rushikesh Akolkar");
		model.addAttribute("date", new Date());
		
		return "about";
	}
	
	//handling Iteration
	@GetMapping("loop")
	public String iteratehandler(Model model) {
		
		//creating collection and list
		
		List<String> al = List.of("Anikit","Karan","Jhon","Laxmiman");
		
		model.addAttribute("names", al);
		
		return "iterate";
		
	}
	
	//handler for conditional statment
	@GetMapping("/condition")
	public String conditionalhandler(Model m)
	{
		System.out.println("Condition executed...");
		m.addAttribute("isActive",true);
		m.addAttribute("gender","F");
		
		List<Integer> l = List.of(233,33,55,66);
		m.addAttribute("mylist",l);
		
		return "condition";
	}
	
	//Handler for including fragments
	@GetMapping("/service")
	public String servicesHandler(Model m)
	{
		m.addAttribute("title", "i like to eat samosa");
		m.addAttribute("subtitle", LocalDateTime.now().toString());
		return "service";
		
	}
	//for new about
	@GetMapping("/newabout")
	public String newAbout()
	{
		return "aboutnew";
	}
	
	@GetMapping("/contact")
	public String contact()
	{
		return "contact";
	}

}
