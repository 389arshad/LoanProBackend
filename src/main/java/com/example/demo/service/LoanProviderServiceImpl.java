package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.demo.beans.LoanProviderAuthority;
import com.example.demo.beans.LoanProviderBean;
import com.example.demo.beans.LoanProviderProfilePickBean;
import com.example.demo.beans.ProfilePickBean;
import com.example.demo.repository.LoanProviderRepository;

@Service
public class LoanProviderServiceImpl implements LoanProviderService {

	@Autowired
	private LoanProviderRepository loanProviderRepository;
	
	@Override
	public LoanProviderBean registerLoanProvider(LoanProviderBean loanProviderBean) {
		LoanProviderAuthority loanProviderAuthority = new LoanProviderAuthority();
		loanProviderAuthority.setEmail(loanProviderBean.getEmail());
		loanProviderAuthority.setAuthority("loanProvider");
		
		loanProviderBean.setLoanProviderAuthority(loanProviderAuthority);	
		
		LoanProviderBean insertedLoanProvider = loanProviderRepository.save(loanProviderBean);
		return insertedLoanProvider;
	}

	@Override
	public LoanProviderBean getLoanProvider(String email) {
		List<LoanProviderBean> loanProviderBeans = loanProviderRepository.findByEmail(email);
		return loanProviderBeans.isEmpty() ? null : loanProviderBeans.get(0);
	}

	@Override
	public LoanProviderBean setProfileImage(LoanProviderProfilePickBean profilePickBean) {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		LoanProviderBean loanProviderBean = loanProviderRepository.findByEmail(email).get(0);
		
		profilePickBean.setEmail(email);
		loanProviderBean.setProfilePickBean(profilePickBean);
		
		LoanProviderBean savedBean = loanProviderRepository.save(loanProviderBean);
		
		return savedBean;
	}

	@Override
	public String getProfilePicPath() {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		LoanProviderBean loanProviderBean = loanProviderRepository.findByEmail(email).get(0);
		
		LoanProviderProfilePickBean profilePickBean = loanProviderBean.getProfilePickBean(); 
		
		if (profilePickBean != null) {
			return profilePickBean.getFilePath();
		}
		
		return null;
	}

	

}
