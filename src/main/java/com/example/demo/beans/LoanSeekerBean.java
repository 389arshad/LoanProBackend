package com.example.demo.beans;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Table(name = "loanseeker")
@Entity
public class LoanSeekerBean {

	@Id
	@NotBlank(message = "Email is required")
	@Email(message = "Must provide email in email format")
	@Column(name = "email")
	private String email;

	@NotBlank(message = "First name can not be empty")
	@Size(min = 3, max = 20, message = "First name must be between 3 to 20 characters long")
	@Column(name = "firstName")
	private String firstName;
	
	@NotBlank(message = "Last name can not be empty")
	@Size(min = 3, max = 20, message = "First name must be between 3 to 20 characters long")
	@Column(name = "lastName")
	private String lastName;
	
//	 ^(?=.*[A-Z])(?=.[a-z]+)(?=.*[@$!%?&])[A-Za-z@$!%*?&]+$ ,,,,,,,,,,  ^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%^&+=]).{8,}$"
	
	@NotBlank(message = "Password can not be empty")
	@Size(min = 8, max = 200, message = "Password must be greater than 8 characters long")
	@Pattern(
		    regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{8,}$",
		    message = "Password must contain at least one uppercase letter, lowercase letters, and a special symbol"
		)
	@Column(name = "pwd")
	private String pwd;
	
	@NotBlank(message = "Mobile number is required")
	@Size(min = 10, max = 12)
	@Column(name = "mobile")
	private String mobile;
	
	@Size(min = 12, max = 12, message = "Aadhar Number should be 12 characters long")
	@Column(name = "addhar")
	private String aadharNumber;
	
	@Size(min = 10, max = 10, message = "Pan Number should be 10 characters long")
	@Column(name = "pan")
	private String panNumber;
	
	@Size(min = 10, max = 10, message = "Dob should be 10 characters long")
	private String dob;
	
	private String gender;
	
	@Column(name = "bio")
	private String bio;
	
	public String getBio() {
		return bio;
	}
	public void setBio(String bio) {
		this.bio = bio;
	}
	@OneToOne(mappedBy = "loanSeeker", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	private LoanSeekerAddr loanSeekerAddr;
	
	@OneToOne(mappedBy = "loanSeekerBean", cascade = CascadeType.ALL)
	private LoanSeekerAuthority loanSeekerAuthority;
	
	@OneToOne(mappedBy = "loanSeekerBean", cascade = CascadeType.ALL, orphanRemoval = true)
	private LoanSeekerBusiness loanSeekerBusiness;
	
	@OneToOne(mappedBy = "loanSeekerBean", cascade = CascadeType.ALL, orphanRemoval = true)
	private LoanSeekerEmployment loanSeekerEmployment;
	
	@OneToOne(mappedBy = "loanSeekerBean", cascade = CascadeType.ALL)
	private LoanSeekerProfilePickBean loanSeekerProfilePickBean;
	
	public LoanSeekerBusiness getLoanSeekerBusiness() {
		return loanSeekerBusiness;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public void setLoanSeekerBusiness(LoanSeekerBusiness loanSeekerBusiness) {
		this.loanSeekerBusiness = loanSeekerBusiness;
	}
	public LoanSeekerEmployment getLoanSeekerEmployment() {
		return loanSeekerEmployment;
	}
	public void setLoanSeekerEmployment(LoanSeekerEmployment loanSeekerEmployment) {
		this.loanSeekerEmployment = loanSeekerEmployment;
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
	public LoanSeekerAuthority getLoanSeekerAuthority() {
		return loanSeekerAuthority;
	}
	public void setLoanSeekerAuthority(LoanSeekerAuthority loanSeekerAuthority) {
		this.loanSeekerAuthority = loanSeekerAuthority;
	}
	public LoanSeekerAddr getLoanSeekerAddr() {
		return loanSeekerAddr;
	}
	public void setLoanSeekerAddr(LoanSeekerAddr loanSeekerAddr) {
		this.loanSeekerAddr = loanSeekerAddr;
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
	public String getPwd() {
		return pwd;
	}
	public void setPwd(String pwd) {
		this.pwd = pwd;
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
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public LoanSeekerProfilePickBean getLoanSeekerProfilePickBean() {
		return loanSeekerProfilePickBean;
	}
	public void setLoanSeekerProfilePickBean(LoanSeekerProfilePickBean loanSeekerProfilePickBean) {
		this.loanSeekerProfilePickBean = loanSeekerProfilePickBean;
	}
	
	
}
