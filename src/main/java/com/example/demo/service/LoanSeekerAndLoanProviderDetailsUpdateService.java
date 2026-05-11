package com.example.demo.service;

import com.example.demo.dtoBean.LoanProviderDetailsDto;
import com.example.demo.dtoBean.LoanSeekerDetailsDto;

public interface LoanSeekerAndLoanProviderDetailsUpdateService {

	public LoanSeekerDetailsDto updateLoanSeekerDetails(LoanSeekerDetailsDto loanSeekerDetailsDto);
	public LoanProviderDetailsDto updateLoanProviderDetails(LoanProviderDetailsDto loanProviderDetailsDto);
}
