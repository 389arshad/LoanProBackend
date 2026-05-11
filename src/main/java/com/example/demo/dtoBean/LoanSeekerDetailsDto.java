package com.example.demo.dtoBean;

import org.antlr.v4.runtime.misc.TestRig;

import com.example.demo.beans.LoanSeekerAddr;

public class LoanSeekerDetailsDto {

	private String email;
	private String firstName;
	private String lastName;
	private String dob;
	private String aadharNumber;
	private String panNumber;
	private String mobile;
	private String bio;
	private String gender;
	
	private LoanSeekerBusinessDto loanSeekerBusiness;

	private LoanSeekerEmploymentDto loanSeekerEmployment;

	private LoanSeekerAddrDto loanSeekerAddr;
	

	public String getBio() {
		return bio;
	}

	public void setBio(String bio) {
		this.bio = bio;
	}

	public LoanSeekerAddrDto getLoanSeekerAddr() {
		return loanSeekerAddr;
	}

	public void setLoanSeekerAddr(LoanSeekerAddrDto loanSeekerAddr) {
		this.loanSeekerAddr = loanSeekerAddr;
	}

	public LoanSeekerBusinessDto getLoanSeekerBusiness() {
		return loanSeekerBusiness;
	}

	public void setLoanSeekerBusiness(LoanSeekerBusinessDto loanSeekerBusiness) {
		this.loanSeekerBusiness = loanSeekerBusiness;
	}

	public LoanSeekerEmploymentDto getLoanSeekerEmployment() {
		return loanSeekerEmployment;
	}

	public void setLoanSeekerEmployment(LoanSeekerEmploymentDto loanSeekerEmployment) {
		this.loanSeekerEmployment = loanSeekerEmployment;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public String getAadharNumber() {
		return aadharNumber;
	}

	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}

	public String getPanNumber() {
		return panNumber;
	}

	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}
	
	
}
