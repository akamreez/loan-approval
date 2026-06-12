package com.example.loanapproval.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.loanapproval.entity.LoanApplication;
import com.example.loanapproval.repository.LoanApplicationRepository;
import com.example.loanapproval.service.LoanApplicationService;


import org.springframework.ui.Model;
//we need this model import because when we want to return a html page based on data we receive , we need this import


@Controller
public class LoanApplicationController {
	
	LoanApplicationRepository repo; // not needed as we are not doing db operations in this file
	
	private final LoanApplicationService service;

	public LoanApplicationController(LoanApplicationService service) {
	    this.service = service;
	}
	
	@GetMapping("/")
	public String showLoanForm() {
		
		//users doesnt know methods like this exists in our code , the user does the action of searching localhost:8080:/,
		//then the browser creates http request and spring receives the request and calls the showLoanForm() function
		//this is called inversion of control
		
		return "loan-form";
	}
	
	@PostMapping("/apply")
	public String submitForm(LoanApplication loanApplication, Model model) {
		// the user sends LoanApplication (entity) when he clicks submit
		
		
		
		 LoanApplication savedApplication = service.processLoanApplication(loanApplication); // controller calling the service to do business logic.
		 
		 System.out.println(savedApplication.getName());
		 System.out.println(savedApplication.getStatus());
		 System.out.println(savedApplication.getId());
		 
		 // above lines are temporary check on whether the data is recieved or not
		 
		 System.out.println(model.asMap());
		 model.addAttribute("loanApplication",savedApplication);
		 
		 
		 // above line means take the object savedApplication and give it a name application , this "application" can 
		 // be used to send to result.html 
		 System.out.println(model.asMap());
		 
		 // use as temp check to see whats inside the model
		    return "result"; // this line sends the model to result.html because we use thymeleaf.
	}

}
