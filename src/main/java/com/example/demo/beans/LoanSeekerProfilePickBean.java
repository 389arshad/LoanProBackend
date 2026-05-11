package com.example.demo.beans;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "loanseekerprofilepic")
public class LoanSeekerProfilePickBean {

	@Id
	private String email;
	private String profilePic;
	
	@OneToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "email", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	private LoanSeekerBean loanSeekerBean;

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getProfilePic() {
		return profilePic;
	}

	public void setProfilePic(String profilePic) {
		this.profilePic = profilePic;
	}

	public LoanSeekerBean getLoanSeekerBean() {
		return loanSeekerBean;
	}

	public void setLoanSeekerBean(LoanSeekerBean loanSeekerBean) {
		this.loanSeekerBean = loanSeekerBean;
	}
	
	
}
