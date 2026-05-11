package com.example.demo.requiredInterfaces;

import com.example.demo.beans.LoanSeekerBean;
import com.example.demo.dtoBean.LoanSeekerBeanDto;
import com.example.demo.dtoBean.LoginResponse;

public interface LoanSeekerDetailsProvider {

	public LoanSeekerBean getLoanSeekerDetails(String email);
	public LoanSeekerBeanDto registerLoanSeeker(LoanSeekerBean loanSeekerBean);
	public String saveProfileImage(String imagePath);
	public String getProfileImagePath();
}
