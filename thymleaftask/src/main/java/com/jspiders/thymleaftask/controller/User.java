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
		model.addAttribute("thymleaf", "wow nice");
		return "index";
		
	}
	@GetMapping("/email")
	public void display_email() {
		
	}
	@GetMapping("/age")
	public void display_age() {
		
	}
	@GetMapping("/mobno")
	public void display_mob_no() {
		
	}
	@GetMapping("/adress")
	public void display_addres() {
		
	}
	@GetMapping("/gender")
	public void display_gender() {
		
	}
	
}
