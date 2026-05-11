package com.example.demo.service;

import com.example.demo.beans.LoanProviderBean;
import com.example.demo.beans.LoanProviderProfilePickBean;

public interface LoanProviderService {

	public LoanProviderBean getLoanProvider(String email);
	public LoanProviderBean registerLoanProvider(LoanProviderBean loanProviderBean);
	public LoanProviderBean setProfileImage(LoanProviderProfilePickBean loanProviderProfilePickBean);
	public String getProfilePicPath();
}
