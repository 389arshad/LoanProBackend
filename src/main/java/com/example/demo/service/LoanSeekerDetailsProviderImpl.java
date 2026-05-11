package com.example.demo.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.example.demo.beans.LoanSeekerAuthority;
import com.example.demo.beans.LoanSeekerBean;
import com.example.demo.beans.LoanSeekerProfilePickBean;
import com.example.demo.dtoBean.LoanSeekerBeanDto;
import com.example.demo.dtoBean.LoginResponse;
import com.example.demo.repository.LoanSeekerRepository;
import com.example.demo.requiredInterfaces.LoanSeekerDetailsProvider;

@Component
public class LoanSeekerDetailsProviderImpl implements LoanSeekerDetailsProvider {

	@Autowired
	private LoanSeekerRepository repository;
	
	@Autowired
	private ModelMapper mapper;
	
	@Override
	public LoanSeekerBean getLoanSeekerDetails(String email) {
		List<LoanSeekerBean> loanSeekerBean = repository.findByEmail(email);
		return loanSeekerBean.isEmpty() ? null : loanSeekerBean.get(0);
	}

	@Override
	public LoanSeekerBeanDto registerLoanSeeker(LoanSeekerBean loanSeekerBean) {
		LoanSeekerAuthority loanSeekerAuthority = new LoanSeekerAuthority();
		loanSeekerAuthority.setEmail(loanSeekerBean.getEmail());
		loanSeekerAuthority.setAuthorities("loanSeeker");
		
		loanSeekerBean.setLoanSeekerAuthority(loanSeekerAuthority);
		
		LoanSeekerBean storedLoanSeeker = repository.save(loanSeekerBean);
		LoanSeekerBeanDto loanSeekerBeanDto = mapper.map(storedLoanSeeker, LoanSeekerBeanDto.class);
		return loanSeekerBeanDto;
	}

	@Override
	public String saveProfileImage(String imagePath) {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		
		LoanSeekerBean loanSeekerBean = repository.findByEmail(email).get(0);
		LoanSeekerProfilePickBean loanSeekerProfilePickBean = loanSeekerBean.getLoanSeekerProfilePickBean();
		
		if (loanSeekerProfilePickBean != null) {
			loanSeekerProfilePickBean.setProfilePic(imagePath);
		}else {
			loanSeekerProfilePickBean = new LoanSeekerProfilePickBean();
			loanSeekerProfilePickBean.setEmail(email);
			loanSeekerProfilePickBean.setProfilePic(imagePath);
			loanSeekerProfilePickBean.setLoanSeekerBean(loanSeekerBean);
			loanSeekerBean.setLoanSeekerProfilePickBean(loanSeekerProfilePickBean);
		}
		 repository.save(loanSeekerBean);
		return null;
	}

	@Override
	public String getProfileImagePath() {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		
		LoanSeekerBean loanSeekerBean = repository.findByEmail(email).get(0);
		LoanSeekerProfilePickBean loanSeekerProfilePickBean = loanSeekerBean.getLoanSeekerProfilePickBean();
		
		if (loanSeekerProfilePickBean != null) {
			return loanSeekerProfilePickBean.getProfilePic();
		}
		
		return null;
	}

	
	
}
