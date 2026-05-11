package com.example.demo.beans;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Table(name = "loanprovideraddr")
@Entity
public class LoanProviderAddr {

	@NotBlank(message = "Pincode is required")
	@Size(min = 6, max = 12, message = "Provide valid pincode between 6 to 12 digits")
	@Column(name = "pincode")
	private String pinCode;
	
	@NotBlank(message = "state value can not be blank must provide valid state value")
	private String state;
	
	@NotBlank(message = "City value can not be blank must provide valid city value")
	private String city;

	@NotBlank(message = "Street value can not be blank must provide valid Street value")
	@Column(name = "streetAddr")
	private String street;
	
	@Positive(message = "houseNo can not be in negative")
	@Digits(integer = 6, fraction = 0)
	@Column(name = "houseNo")
	private int houseNo;
	
	@Id
	@Column(name = "providerEmail")
	@Email(message = "Must provide email in email format")
	@JsonIgnore
	private String email;
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "providerEmail", nullable = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	private LoanProviderBean loanProvider;
	
	public String getPinCode() {
		return pinCode;
	}
	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public int getHouseNo() {
		return houseNo;
	}
	public void setHouseNo(int houseNo) {
		this.houseNo = houseNo;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
}
