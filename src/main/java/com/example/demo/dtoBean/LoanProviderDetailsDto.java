package com.example.demo.dtoBean;

import com.example.demo.beans.LoanProviderAddr;

public class LoanProviderDetailsDto {

	private String firstName;
	private String lastName;
	private String mobile;
	private String aadhar;
	private String pan;
	private String email;
	private String bio;
	private String gender;
	
	private LoanProviderAddr loanProviderAddr;
	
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
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getAadhar() {
		return aadhar;
	}
	public void setAadhar(String aadhar) {
		this.aadhar = aadhar;
	}
	public String getPan() {
		return pan;
	}
	public void setPan(String pan) {
		this.pan = pan;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getBio() {
		return bio;
	}
	public void setBio(String bio) {
		this.bio = bio;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public LoanProviderAddr getLoanProviderAddr() {
		return loanProviderAddr;
	}
	public void setLoanProviderAddr(LoanProviderAddr loanProviderAddr) {
		this.loanProviderAddr = loanProviderAddr;
	}
	
	
}
