package com.jspiders.thymleaftask.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/users")
public class User {
	@GetMapping("/name")
	public String display_name(Model model) {
		model.addAttribute("thymleaf", "Aarumugha");
		return "index";
		
	}
	@GetMapping("/email")
	public String display_email(Model model) {
		model.addAttribute("thymleaf", "aarumugha@gmail.com");
		return "index";
	}
	@GetMapping("/age")
	public String display_age(Model model) {
		model.addAttribute("thymleaf","900");
		return "index";
		
	}
	@GetMapping("/mobno")
	public String display_mob_no(Model model) {
		model.addAttribute("thymleaf", "9087614532");
		return "index";
		
	}
	@GetMapping("/adress")
	public String display_addres(Model model) {
		model.addAttribute("thymleaf", "portugal");
		return "index";
	}
	@GetMapping("/gender")
	public String display_gender(Model model) {
		model.addAttribute("thymleaf", "male");
		return "index";
	}
	
}
