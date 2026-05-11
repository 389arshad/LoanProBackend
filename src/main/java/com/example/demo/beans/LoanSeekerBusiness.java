package com.example.demo.beans;

import java.awt.Desktop.Action;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "loanseekerbusiness")
public class LoanSeekerBusiness {

	@Id
	@NotBlank(message = "Email is required")
	@Email(message = "Email should be in email format")
	private String email;
	
	@NotBlank(message = "Business Name required")
	@Size(min = 3, max = 100, message = "Business name should be more than 3 characters long and less than 100 characters")
	private String businessName;
	
	@NotBlank(message = "Business Type required")
	@Size(min = 3, max = 30, message = "Business type should be more than 3 characters long and less than 30 characters")
	private String businesstype;
	
	@NotBlank(message = "Industry type required")
	@Size(min = 2, max = 40, message = "Industry name should be more than 3 characters long and less than 40 characters")
	private String industry;
	
	@Positive(message = "Annual Revenue can not be in negative")
	private float annualRevenue;
	
	@Positive(message = "Years In Business can not be in negative")
	private int yearsInBusiness;
	
	@Size(min = 3, max = 100, message = "Business name should be more than 3 characters long and less than 100 characters")
	private String gstRegistrationNumber;
	
	@OneToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "email", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	private LoanSeekerBean loanSeekerBean;
	
	public String getBusinessName() {
		return businessName;
	}
	public void setBusinessName(String businessName) {
		this.businessName = businessName;
	}
	public String getBusinesstype() {
		return businesstype;
	}
	public void setBusinesstype(String businesstype) {
		this.businesstype = businesstype;
	}
	public String getIndustry() {
		return industry;
	}
	public void setIndustry(String industry) {
		this.industry = industry;
	}
	public float getAnnualRevenue() {
		return annualRevenue;
	}
	public void setAnnualRevenue(float annualRevenue) {
		this.annualRevenue = annualRevenue;
	}
	public int getYearsInBusiness() {
		return yearsInBusiness;
	}
	public void setYearsInBusiness(int yearsInBusiness) {
		this.yearsInBusiness = yearsInBusiness;
	}
	public String getGstRegistrationNumber() {
		return gstRegistrationNumber;
	}
	public void setGstRegistrationNumber(String gstRegistrationNumber) {
		this.gstRegistrationNumber = gstRegistrationNumber;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public LoanSeekerBean getLoanSeekerBean() {
		return loanSeekerBean;
	}
	public void setLoanSeekerBean(LoanSeekerBean loanSeekerBean) {
		this.loanSeekerBean = loanSeekerBean;
	}
	
	
}
