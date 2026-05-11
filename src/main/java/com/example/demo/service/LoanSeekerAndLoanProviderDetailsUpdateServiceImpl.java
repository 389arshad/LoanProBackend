package com.example.demo.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.demo.beans.LoanProviderBean;
import com.example.demo.beans.LoanSeekerBean;
import com.example.demo.dtoBean.LoanProviderDetailsDto;
import com.example.demo.dtoBean.LoanSeekerDetailsDto;
import com.example.demo.repository.LoanProviderRepository;
import com.example.demo.repository.LoanSeekerRepository;

import jakarta.validation.constraints.Email;

@Service
public class LoanSeekerAndLoanProviderDetailsUpdateServiceImpl
		implements LoanSeekerAndLoanProviderDetailsUpdateService {

	@Autowired
	private LoanSeekerRepository loanSeekerRepository;
	
	@Autowired
	private LoanProviderRepository loanProviderRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Override
	public LoanSeekerDetailsDto updateLoanSeekerDetails(LoanSeekerDetailsDto loanSeekerDetailsDto) {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		loanSeekerDetailsDto.setEmail(email);
		LoanSeekerBean loanSeekerBean = modelMapper.map(loanSeekerDetailsDto, LoanSeekerBean.class);
		
		LoanSeekerBean fetchedloanSeekerBeanData = loanSeekerRepository.findByEmail(email).get(0);
		if(fetchedloanSeekerBeanData == null)
			return null;
		loanSeekerBean.setPwd(fetchedloanSeekerBeanData.getPwd());
		if (loanSeekerBean.getLoanSeekerBusiness() != null) {
			loanSeekerBean.getLoanSeekerBusiness().setEmail(email);
			loanSeekerBean.setLoanSeekerEmployment(null);
		}
		else if(loanSeekerBean.getLoanSeekerEmployment() != null) {
			loanSeekerBean.getLoanSeekerEmployment().setEmail(email);
				loanSeekerBean.setLoanSeekerBusiness(null);
		}
		if(loanSeekerBean.getLoanSeekerAddr() != null)
			loanSeekerBean.getLoanSeekerAddr().setEmail(loanSeekerBean.getEmail());
		LoanSeekerBean updatedLoanSeekerDetails = loanSeekerRepository.save(loanSeekerBean);
		LoanSeekerDetailsDto updatedLoanSeekerDetailsDto = modelMapper.map(updatedLoanSeekerDetails, LoanSeekerDetailsDto.class);	
		return updatedLoanSeekerDetailsDto;
	}

	@Override
	public LoanProviderDetailsDto updateLoanProviderDetails(LoanProviderDetailsDto loanProviderDetailsDto) {
		String email = SecurityContextHolder.getContext().getAuthentication().getName();;
		LoanProviderBean loanProviderBeanLoadedData = loanProviderRepository.findByEmail(email).get(0);
		loanProviderDetailsDto.setEmail(email);
		if (loanProviderBeanLoadedData == null) {
			return null;
		}
		LoanProviderBean loanProviderBean = modelMapper.map(loanProviderDetailsDto, LoanProviderBean.class);
		if (loanProviderBean.getLoanProviderAddr() != null) {
			loanProviderBean.getLoanProviderAddr().setEmail(loanProviderBean.getEmail());
		}
		loanProviderBean.setPwd(loanProviderBeanLoadedData.getPwd());
		LoanProviderBean updatedLoanProviderDetails = loanProviderRepository.save(loanProviderBean);
		
		LoanProviderDetailsDto returnData = modelMapper.map(updatedLoanProviderDetails, LoanProviderDetailsDto.class);
				
		return returnData;
	}

}
