package com.wytm.loginDemo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.wytm.loginDemo.dto.LoginDTO;
import com.wytm.loginDemo.dto.RegisterDTO;
import com.wytm.loginDemo.service.UserService;

import jakarta.validation.Valid;
import lombok.val;

@RequestMapping("/")
@Controller
public class UserController {
	
	@Autowired
	UserService userService;
	
	@GetMapping("/index")
	public String index() {	
		return "index";
	}
	
	@GetMapping("/login-form")
	public ModelAndView showLoginForm() {
		
		return new ModelAndView("login","loginUser" , new LoginDTO());
	}
	
	@GetMapping("/register-form")
	public ModelAndView showRegisterForm() {
		return new ModelAndView("register","regUser",new RegisterDTO());
	}
	
	
	@PostMapping("/login")
	public String login(@Valid @ModelAttribute("loginUser") LoginDTO user,BindingResult br,RedirectAttributes ra) {
		
		if ( br.hasErrors()) {
			return "login";
		}
		
		
		if(userService.authenticate(user)) {
			
			ra.addFlashAttribute("msg","Welcome "+ user.getEmail());
			return "redirect:/index";
		}
		else {
			ra.addFlashAttribute("error","Somethin went wrong");
			return "redirect:/login-form";
		}
		
		
		
		

	}
	
	@PostMapping("/register")
	public String register(@Valid @ModelAttribute("regUser") RegisterDTO user,BindingResult br,RedirectAttributes ra) {
		
		if ( br.hasErrors()) {
			return "register";
		}
		
		if(userService.checkDuplicateEmail(user)) {
			ra.addFlashAttribute("error","Email Already Exists");
			return "redirect:/register-form";
		}
		
		if(userService.register(user)) {
			ra.addFlashAttribute("msg","Welcome user " +user.getEmail() + " Please Login First " );
			return "redirect:/login-form";
		}
		else {
			ra.addFlashAttribute("error","Something went worng While creating user");
			return "redirect:/register-form";
		}
		
		
	}

}
