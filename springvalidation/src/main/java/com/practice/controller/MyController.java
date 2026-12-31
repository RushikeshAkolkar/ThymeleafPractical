package com.practice.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.practice.entities.LoginData;

import jakarta.validation.Valid;


@Controller
public class MyController {

	@GetMapping("/form")
	public String openForm(Model model)
	{
		System.out.println("opening form");
		model.addAttribute("loginData",new LoginData());
		return "form";
	}
	
	//handler for proccessing form
	@PostMapping("/process")
	public String proccessform(@Valid @ModelAttribute("loginData") LoginData loginData,BindingResult result)//binding result after @valid annotation
	{
		if(result.hasErrors())
		{
			return "form";
		}
		System.out.println(loginData);
		return "success";
	}
}
