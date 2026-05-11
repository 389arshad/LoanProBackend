package com.example.demo.beans;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "loanProviderProfilePic")
public class LoanProviderProfilePickBean {

	@Column(name = "providerEmail")
	@Id
	private String email;
	
	@Column(name = "profilePic")
	private String filePath;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "providerEmail", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	private LoanProviderBean loanProviderBean;
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	
	
}
