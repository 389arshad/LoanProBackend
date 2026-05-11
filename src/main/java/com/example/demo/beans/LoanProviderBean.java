package com.example.demo.beans;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Table(name = "loanprovider")
@Entity
public class LoanProviderBean {

	@NotBlank(message = "First name can not be empty")
	@Size(min = 3, max = 20, message = "First name must be between 3 to 20 characters long")
	@Column(name = "firstName")
	private String firstName;
	
	@NotBlank(message = "Last name can not be empty")
	@Size(min = 3, max = 20, message = "First name must be between 3 to 20 characters long")
	@Column(name = "lastName")
	private String lastName;
	
	@Id
	@Email(message = "Must provide email in email format")
	private String email;
	
	@NotBlank(message = "Mobile number is required")
	@Size(min = 10, max = 20, message = "Mobile number must be 10 digits or greater than that")
	private String mobile;
	
	@Size(min = 12, max = 12, message = "Aadhar card must be in 12 digits")
	private String aadhar;
	
	@Size(min = 9, max = 9, message = "Pan card must be in 9 digits")
	private String pan;
	
	
	private String gender;
	
	@Size(min = 20, max = 200, message = "Bio must be between 20 to 200 characters long")
	private String bio;
	
	@NotBlank(message = "Password can not be empty")
	@Size(min = 8, max = 200, message = "Password must be greater than 8 characters long")
	@Pattern(
			regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$",
		    message = "Password must contain at least one uppercase letter, lowercase letters, and a special symbol"
		)
	private String pwd;
	
	@OneToOne(mappedBy = "loanProvider", cascade = CascadeType.ALL)
	private LoanProviderAddr loanProviderAddr;
	
	@OneToOne(mappedBy = "loanProviderBean", cascade = CascadeType.ALL)
	private LoanProviderAuthority loanProviderAuthority;
	
	@OneToOne(mappedBy = "loanProviderBean", cascade = CascadeType.ALL)
	private LoanProviderProfilePickBean loanProviderProfilePickBean;
	
	public LoanProviderAddr getLoanProviderAddr() {
		return loanProviderAddr;
	}
	public void setLoanProviderAddr(LoanProviderAddr loanProviderAddr) {
		this.loanProviderAddr = loanProviderAddr;
	}
	public LoanProviderAuthority getLoanProviderAuthority() {
		return loanProviderAuthority;
	}
	public void setLoanProviderAuthority(LoanProviderAuthority loanProviderAuthority) {
		this.loanProviderAuthority = loanProviderAuthority;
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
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
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getBio() {
		return bio;
	}
	public void setBio(String bio) {
		this.bio = bio;
	}
	public String getPwd() {
		return pwd;
	}
	public void setPwd(String pwd) {
		this.pwd = pwd;
	}
	public LoanProviderProfilePickBean getProfilePickBean() {
		return loanProviderProfilePickBean;
	}
	public void setProfilePickBean(LoanProviderProfilePickBean loanProviderProfilePickBean) {
		this.loanProviderProfilePickBean = loanProviderProfilePickBean;
	}
	
	
}
