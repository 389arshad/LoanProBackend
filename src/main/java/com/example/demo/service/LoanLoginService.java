package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.beans.LoanProviderBean;
import com.example.demo.beans.LoanSeekerBean;
import com.example.demo.repository.LoanProviderRepository;
import com.example.demo.repository.LoanSeekerRepository;

@Service
public class LoanLoginService implements UserDetailsService {

	@Autowired
	private LoanSeekerRepository loanSeekerRegis;
	
	@Autowired
	private LoanProviderRepository loanProviderRegis;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		UserDetails userDetails;
		List<LoanProviderBean> loanProviderBeans;
		List<LoanSeekerBean> loanSeeker = loanSeekerRegis.findByEmail(username);
		LoanSeekerBean loanSeekerBean =  loanSeeker.isEmpty() ? null : loanSeeker.get(0);
		
		if(loanSeekerBean == null) {
			loanProviderBeans = loanProviderRegis.findByEmail(username);
			LoanProviderBean loanProviderBean = loanProviderBeans.isEmpty() ? null : loanProviderBeans.get(0);
			if (loanProviderBean == null) {
				throw new UsernameNotFoundException(username+" not found");
			}
			userDetails = new User(loanProviderBean.getEmail(), loanProviderBean.getPwd(), List.of(new SimpleGrantedAuthority(loanProviderBean.getLoanProviderAuthority().getAuthority())));
		}
		else
			userDetails = new User(loanSeekerBean.getEmail(), loanSeekerBean.getPwd(), List.of(new SimpleGrantedAuthority(loanSeekerBean.getLoanSeekerAuthority().getAuthorities())));
		return userDetails;
	}


}
