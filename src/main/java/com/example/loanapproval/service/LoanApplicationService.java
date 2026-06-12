package com.example.loanapproval.service;

import org.springframework.stereotype.Service;


import com.example.loanapproval.entity.LoanApplication;
import com.example.loanapproval.entity.LoanStatus;
import com.example.loanapproval.repository.LoanApplicationRepository;

//the entity java class is LoanApplication , from then we created LoanApplicationRepository , LoanApplicationController and
//LoanApplicationService => seems like naming convention

@Service
public class LoanApplicationService {
	

	private final LoanApplicationRepository repo; // need this object to do db operations

    public LoanApplicationService(LoanApplicationRepository repo) {
        this.repo = repo;
    }
    
    //before writing service methods , u should ask whats the input and whats the output r we returning?
    //input most of the time will be entity and output also will be entity 
    
    public LoanApplication processLoanApplication(LoanApplication loanApplication) {
    	
    	if (loanApplication.getCreditScore() > 750) {

            loanApplication.setStatus(LoanStatus.APPROVED); //loanstatus have to be imported
            loanApplication.setReason("Excellent credit score");

        } else if (loanApplication.getCreditScore() > 650
                && loanApplication.getSalary() > 100000) {

            loanApplication.setStatus(LoanStatus.APPROVED);
            loanApplication.setReason("Approved based on salary and credit score");

        } else {

            loanApplication.setStatus(LoanStatus.REJECTED);
            loanApplication.setReason("Credit score or salary criteria not met");

        }

        return repo.save(loanApplication);
    }
    	
    
    }
    
    

