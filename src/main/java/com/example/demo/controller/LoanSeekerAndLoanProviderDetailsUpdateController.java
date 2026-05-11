package com.example.demo.controller;

import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dtoBean.LoanProviderDetailsDto;
import com.example.demo.dtoBean.LoanSeekerDetailsDto;
import com.example.demo.service.LoanSeekerAndLoanProviderDetailsUpdateService;

@RestController
@RequestMapping("/api/v1")
public class LoanSeekerAndLoanProviderDetailsUpdateController {

	@Autowired
	private LoanSeekerAndLoanProviderDetailsUpdateService loanSeekerAndLoanProviderDetailsUpdateService;
	
	@PutMapping("/loanSeekerUpdate")
	public ResponseEntity<?> updateLoanSeekerDetails(@RequestBody LoanSeekerDetailsDto loanSeekerDetailsDto){
		LoanSeekerDetailsDto updatedLoanSeekerDetailsDto = loanSeekerAndLoanProviderDetailsUpdateService.updateLoanSeekerDetails(loanSeekerDetailsDto);
		
		if (updatedLoanSeekerDetailsDto == null) {
			return ResponseEntity.badRequest().body(new HashMap<>().put("email", "Email not found"));
		}
		return ResponseEntity.status(HttpStatus.OK).body(updatedLoanSeekerDetailsDto);
	}
	
	@PutMapping("/loanProviderUpdate")
	public ResponseEntity<?> updateLoanProviderDetails(@RequestBody LoanProviderDetailsDto loanProviderDetailsDto){
		LoanProviderDetailsDto updatedLoanProviderDeatails = loanSeekerAndLoanProviderDetailsUpdateService.updateLoanProviderDetails(loanProviderDetailsDto);
		
		if(updatedLoanProviderDeatails == null) {
			return ResponseEntity.badRequest().body(new HashMap<>().put("email", "Provided email not found"));
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(updatedLoanProviderDeatails);
	}
}
