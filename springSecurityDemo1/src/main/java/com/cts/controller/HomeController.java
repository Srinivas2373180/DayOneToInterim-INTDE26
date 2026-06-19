package com.cts.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HomeController {

	
	 @GetMapping("/public/home")
	    public String publicHome() {
	        return "Welcome! This page is public.";
	    }

	    @GetMapping("/user/dashboard")
	    public String userDashboard() {
	        return "Hello User! This is your private dashboard.";
	    }

	    @GetMapping("/admin/panel")
	    public String adminPanel() {
	        return "Hello Admin! Welcome to the control center.";
	    }

	    @GetMapping("/any/extra-secure")
	    @PreAuthorize("hasRole('ADMIN')") // Alternative method-level validation
	    public String extraSecure() {
	        return "Highly restricted admin area.";
	    }
}







//https://www.unlogged.io/post/integrating-jwt-with-spring-security-6-in-spring-boot-3
