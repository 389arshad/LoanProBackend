package com.example.demo.beans;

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
@Table(name = "loanseekeremployment")
public class LoanSeekerEmployment {

	@NotBlank(message = "Email is required")
	@Email(message = "Email should be in email format")
	@Id
	private String email;
	
	@NotBlank(message = "Company name is required")
	@Size(min = 3, max = 30, message = "Company name must be between 3 to 30 characters")
	private String companyName;
	
	@NotBlank(message = "Job role is required")
	@Size(min = 3, max = 20, message = "Job role must be grater than 3 characters")
	private String jobRole;
	
	@Positive
	private float montlySalary;
	
	@NotBlank(message = "Employment Type can not be empty")
	private String employmentType;
	
	@NotBlank(message = "Years of experience can not be empty")
	private String yearOfExperience;
	
	@OneToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "email", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	private LoanSeekerBean loanSeekerBean;

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getJobRole() {
		return jobRole;
	}

	public void setJobRole(String jobRole) {
		this.jobRole = jobRole;
	}

	public float getMontlySalary() {
		return montlySalary;
	}

	public void setMontlySalary(float montlySalary) {
		this.montlySalary = montlySalary;
	}

	public String getEmploymentType() {
		return employmentType;
	}

	public void setEmploymentType(String employmentType) {
		this.employmentType = employmentType;
	}

	public String getYearOfExperience() {
		return yearOfExperience;
	}

	public void setYearOfExperience(String yearOfExperience) {
		this.yearOfExperience = yearOfExperience;
	}

	public LoanSeekerBean getLoanSeekerBean() {
		return loanSeekerBean;
	}

	public void setLoanSeekerBean(LoanSeekerBean loanSeekerBean) {
		this.loanSeekerBean = loanSeekerBean;
	}
	
	
}
