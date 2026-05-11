package com.example.demo.controller;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;


import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.function.EntityResponse;

import com.example.demo.beans.LoanProviderBean;
import com.example.demo.beans.LoanProviderProfilePickBean;
import com.example.demo.beans.LoanSeekerBean;
import com.example.demo.beans.LoanSeekerProfilePickBean;
import com.example.demo.dtoBean.LoanProviderDetailsDto;
import com.example.demo.dtoBean.LoanProviderProfileDto;
import com.example.demo.dtoBean.LoanSeekerDetailsDto;
import com.example.demo.dtoBean.LoanSeekerProfileDetailsDto;
import com.example.demo.service.LoanProviderService;
import com.example.demo.service.LoanSeekerDetailsProviderImpl;

@RestController
@RequestMapping("/api/v1")
public class LoanSeekerAndLoanProviderDetailsProviderController {

	@Autowired
	private LoanSeekerDetailsProviderImpl loanSeekerDetailsProviderImpl;
	
	@Autowired
	private LoanProviderService loanProviderService;
	
	@Autowired ModelMapper modelMapper;
	
	@GetMapping("/loanSeekerDetails")
	private ResponseEntity<?> getLoanSeekerDetails(){
		
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		
		LoanSeekerBean loanSeekerBean = loanSeekerDetailsProviderImpl.getLoanSeekerDetails(email);
//		if (loanSeekerBean == null) {
//			Map<String, String> response = new HashMap<>();
//			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response.put("user", "User with given email is not found"));
//		}
		
		LoanSeekerDetailsDto loanSeekerDetailsDto = modelMapper.map(loanSeekerBean, LoanSeekerDetailsDto.class);
		
		return ResponseEntity.status(HttpStatus.OK).body(loanSeekerDetailsDto);
	}
	
	@GetMapping("/loanSeekerProfileDetails")
	public ResponseEntity<?> getLoanSeekerProfileDetails(){
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		String fullName;
		LoanSeekerBean loanSeekerBean = loanSeekerDetailsProviderImpl.getLoanSeekerDetails(email);

		
		modelMapper.typeMap(LoanSeekerBean.class, LoanSeekerProfileDetailsDto.class).addMappings(mapper -> {
			mapper.map(src -> src.getFirstName(), LoanSeekerProfileDetailsDto::setFirstName);
			mapper.map(src -> src.getLastName(), LoanSeekerProfileDetailsDto::setLastName);
			mapper.map(src -> src.getLoanSeekerAddr().getCity(), LoanSeekerProfileDetailsDto::setCity);
			mapper.map(src -> src.getLoanSeekerAddr().getState(), LoanSeekerProfileDetailsDto::setState);
		});
		
		LoanSeekerProfileDetailsDto loanSeekerProfileDetailsDto = modelMapper.map(loanSeekerBean, LoanSeekerProfileDetailsDto.class);
		
		
		
		return ResponseEntity.status(HttpStatus.OK).body(loanSeekerProfileDetailsDto);
	}
	
	@GetMapping("/loanProviderDetails")
	public ResponseEntity<?> getLoanProviderDetails(){
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		
		LoanProviderBean loanProviderBean = loanProviderService.getLoanProvider(email);
		
		LoanProviderDetailsDto loanProviderDetailsDto = modelMapper.map(loanProviderBean, LoanProviderDetailsDto.class);
		
		return ResponseEntity.status(HttpStatus.OK).body(loanProviderDetailsDto);
	}
	
	@GetMapping("/loanProviderProfileDetails")
	public ResponseEntity<?> getLoanProviderProfileDetails(){
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		
		LoanProviderBean loanProviderBean = loanProviderService.getLoanProvider(email);		

		LoanProviderProfileDto loanProviderProfileDto = modelMapper.map(loanProviderBean, LoanProviderProfileDto.class);		
		
		return ResponseEntity.ok().body(loanProviderProfileDto);
		
	}
	
	@GetMapping("/loanProviderProfileImg")
	public ResponseEntity<?> getLoanProviderProfilePicture() throws IOException{
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		
		LoanProviderBean loanProviderBean = loanProviderService.getLoanProvider(email);	
		
		LoanProviderProfilePickBean loanProviderProfilePickBean = loanProviderBean.getProfilePickBean();
		
		if (loanProviderProfilePickBean != null) {
			Path filePath = Paths.get(loanProviderProfilePickBean.getFilePath());
			Resource resource = new UrlResource(filePath.toUri());
			
			String contentType = Files.probeContentType(filePath);
			
			return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType)).body(resource);
		}
		
		return ResponseEntity.notFound().build();
	}
	
	@GetMapping("/loanSeekerProfileImg")
	public ResponseEntity<?> getLoanSeekerProfilePicture(){
		
		Map<String, String> message = new HashMap<>();
		
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		LoanSeekerBean loanSeekerBean = loanSeekerDetailsProviderImpl.getLoanSeekerDetails(email);
		
		LoanSeekerProfilePickBean loanSeekerProfilePickBean = loanSeekerBean.getLoanSeekerProfilePickBean();
		
		
		if (loanSeekerProfilePickBean != null) {
			String picPath= loanSeekerProfilePickBean.getProfilePic();
			Path path = Paths.get(picPath);
			try {
				Resource resource = new UrlResource(path.toUri());
				String contentType = Files.probeContentType(path);
				return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType)).body(resource);
			} catch (IOException e) {
				message.put("message", "Some error is occured at server side");
				return ResponseEntity.status(HttpStatusCode.valueOf(500)).body(message);
			}
		}
		
		return ResponseEntity.notFound().build();
	}
}
