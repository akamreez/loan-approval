package com.example.loanapproval.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.loanapproval.entity.LoanApplication;

// the object of this interface can use save(),findall() etc

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Integer> {
	
	//<Entity , primary key wrapper type> is the syntax
	

}
