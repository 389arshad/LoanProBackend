package com.example.demo.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.naming.AuthenticationException;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.beans.LoanProviderBean;
import com.example.demo.beans.LoanProviderProfilePickBean;
import com.example.demo.beans.LoanSeekerBean;
import com.example.demo.dtoBean.LoanProviderBeanDto;
import com.example.demo.dtoBean.LoanSeekerBeanDto;
import com.example.demo.dtoBean.LoginRequest;
import com.example.demo.dtoBean.LoginResponse;
import com.example.demo.service.LoanProviderService;
import com.example.demo.service.LoanSeekerDetailsProviderImpl;
import com.example.demo.util.JwtTokenGenClass;

@RestController
@RequestMapping("/api/v1")
public class LoginAndRegisterationController {

	@Autowired
	private AuthenticationManager authenticationManager;
	@Autowired
	private LoanSeekerDetailsProviderImpl providerImpl;
	@Autowired
	private LoanProviderService loanProviderService;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private ModelMapper modelMapper;
	@Autowired
	private JwtTokenGenClass jwtTokenGenClass;
	
	@Value("${profilePic.folder}")
	private String folderName;
	
	@PostMapping("/login")
	public ResponseEntity<?> loanSeekerLoginHandler(@Validated @RequestBody LoginRequest loginRequest){
		LoanSeekerBean loanSeekerBean ;
		LoanProviderBean loanProviderBean;
		LoginResponse loginResponse;
		try {
			Authentication loginDetailsAuthentication = new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword());
			Authentication authentication = authenticationManager.authenticate(loginDetailsAuthentication);
			
			List<String> authorities = new ArrayList<>();
			authentication.getAuthorities().stream().forEach((authority) -> authorities.add(authority.getAuthority()));
			
			if(authorities.get(0).equals("loanSeeker")) {
			loanSeekerBean = providerImpl.getLoanSeekerDetails(authentication.getName());
			
			modelMapper.typeMap(LoanSeekerBean.class, LoginResponse.class)
					   .addMapping(src -> src.getLoanSeekerAuthority().getAuthorities(), LoginResponse::setAuthority);
			
			loginResponse = modelMapper.map(loanSeekerBean, LoginResponse.class);
			}else {
				loanProviderBean = loanProviderService.getLoanProvider(authentication.getName());
				
				modelMapper.typeMap(LoanProviderBean.class, LoginResponse.class)
				   .addMapping(src -> src.getLoanProviderAuthority().getAuthority(), LoginResponse::setAuthority);
				
				loginResponse = modelMapper.map(loanProviderBean, LoginResponse.class);
			}
			String jwtToken = jwtTokenGenClass.getJwtToken(authentication);
			loginResponse.setJwt(jwtToken);
			
			return ResponseEntity.status(HttpStatus.OK).body(loginResponse);

		} catch (BadCredentialsException e) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Username and Password");
		}catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Username and Password");
		}
	}
	
	@PostMapping("/register/loanSeeker")
	public ResponseEntity<?> LoanSeekerRegistration(@Validated @RequestBody LoanSeekerBean loanSeekerBean)
	{
		if (loanSeekerBean != null) {
			LoanSeekerBean isLoanSeekerAlreadyRegistered = providerImpl.getLoanSeekerDetails(loanSeekerBean.getEmail());
//			if (isLoanSeekerAlreadyRegistered != null) {
//				Map<String, String> responseBody = new HashMap<>();
//				return ResponseEntity.status(HttpStatusCode.valueOf(409)).body(responseBody.put("alreadyRegistered", "User is already registered with provided email"));
//			}
			
			RegisteredAccountChecker checker = isLoanSeekerOrLoanProviderAccountAlreadyExist(loanSeekerBean.getEmail());
			
			if (checker.isLoanSeekerExist()) {
				Map<String, String> responseBody = new HashMap<>();
				responseBody.put("alreadyRegistered", "User is already registered with provided email");
				return ResponseEntity.status(HttpStatusCode.valueOf(409)).body(responseBody);
			}
			
			if (checker.isLoanProviderExist()) {
				Map<String, String> responseBody = new HashMap<>();
				responseBody.put("alreadyRegistered", "User is already registered as Loan Provider");
				return ResponseEntity.status(HttpStatusCode.valueOf(409)).body(responseBody);
			}
			
			loanSeekerBean.setPwd(passwordEncoder.encode(loanSeekerBean.getPwd()));
			LoanSeekerBeanDto savedLoanSeeker = providerImpl.registerLoanSeeker(loanSeekerBean);
//			System.out.println(loanSeekerBean);
			return ResponseEntity.status(HttpStatus.CREATED).body(savedLoanSeeker);
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new HashMap<>().put("message", "Please provide valid Data"));
		
	}
	
	@PostMapping("/register/loanProvider")
	public ResponseEntity<?> LoanProviderRegistration(@Validated @RequestBody LoanProviderBean loanProviderBean)
	{
		LoanProviderBean isLoanProviderAlreadyRegistered = loanProviderService.getLoanProvider(loanProviderBean.getEmail());
		
//		if (isLoanProviderAlreadyRegistered != null) {
//			Map<String, String> responseBody = new HashMap<>();;
//			return ResponseEntity.status(HttpStatusCode.valueOf(409)).body(responseBody.put("alreadyRegistered", "User is already registered with provided email"));
//		}
		
		RegisteredAccountChecker checker = isLoanSeekerOrLoanProviderAccountAlreadyExist(loanProviderBean.getEmail());
		
		if (checker.isLoanSeekerExist()) {
			Map<String, String> responseBody = new HashMap<>();
			responseBody.put("alreadyRegistered", "User is already registered as Loan Seeker");
			return ResponseEntity.status(HttpStatusCode.valueOf(409)).body(responseBody);
		}
		
		if (checker.isLoanProviderExist) {
			Map<String, String> responseBody = new HashMap<>();
			responseBody.put("alreadyRegistered", "User is already registered with provided Email");
			return ResponseEntity.status(HttpStatusCode.valueOf(409)).body(responseBody);
		}
		
		loanProviderBean.setPwd(passwordEncoder.encode(loanProviderBean.getPwd()));
		LoanProviderBean savedLoanProvider = loanProviderService.registerLoanProvider(loanProviderBean);
		LoanProviderBeanDto responseLoanProviderDto = modelMapper.map(savedLoanProvider, LoanProviderBeanDto.class) ;
//		System.out.println(loanSeekerBean);
		return ResponseEntity.status(HttpStatus.CREATED).body(responseLoanProviderDto);
	}
	
	@PostMapping("/loanProviderProfilePicture")
	public ResponseEntity<?> uploadProfilePictuure(@RequestParam("profilePicutre") MultipartFile file) throws IOException{

		Map<String, String> responseMessage = new HashMap<>();

		String profilePicPath = loanProviderService.getProfilePicPath();
		
		ResponseEntity<?> returnedResponse = validateMultipartFile(file);
		if (returnedResponse != null) {
			return returnedResponse;
		}
		
		String extension = generateExtensionForImageFile(file);
		
		if (extension == null) {
			responseMessage.put("message", "Image type is not supported");
			ResponseEntity.badRequest().body(responseMessage);
		}
		
		File folder = new File(folderName);
		
		
		if(!folder.exists()) {
			folder.mkdir();
		}

		String generatedFileName ;
		Path filePath ;
		if (profilePicPath != null) {
			String storedFileName = profilePicPath.substring(0, profilePicPath.indexOf("."));
			storedFileName = storedFileName+extension;
			
			generatedFileName = storedFileName;
			filePath = Paths.get(generatedFileName);
		}else {
			generatedFileName = UUID.randomUUID().toString().concat(extension);
			filePath = Paths.get(folder+"//"+generatedFileName);
		}
		
		

		
		Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
		
		
		LoanProviderProfilePickBean profilePickBean = new LoanProviderProfilePickBean();
		profilePickBean.setFilePath(filePath.toAbsolutePath().toString());
		
		loanProviderService.setProfileImage(profilePickBean); 
		
		return ResponseEntity.status(HttpStatus.CREATED).body(responseMessage.put("message", "Image is saved successfully"));
	}
	
	@PostMapping("/loanSeekerProfilePicUpload")
	public ResponseEntity<?> uploadLoanSeekerProfilePicture(@RequestParam("profilePicture") MultipartFile file){
		
		Map<String, String> message = new HashMap<>();
		
		
		ResponseEntity<?> returnedResponse = validateMultipartFile(file);
		if (returnedResponse != null) {
			return returnedResponse;
		}
		
		
		String extension = generateExtensionForImageFile(file);
		
		if (extension == null) {
			message.put("message", "Image type is not supported");
			return ResponseEntity.badRequest().body(message);
		}
		
		
		File folder = new File(folderName);
		
		if (!folder.exists()) {
			folder.mkdir();
		}
		
		Path filePath;
		String profileImgPath = providerImpl.getProfileImagePath();
		String storedFileExtension = "";
		if (profileImgPath != null) {
			String fileWithPath = profileImgPath.substring(0, profileImgPath.indexOf("."));
			fileWithPath = fileWithPath+extension;
			filePath = Paths.get(fileWithPath);
			
			storedFileExtension = profileImgPath.substring(profileImgPath.indexOf("."));
		}else {
			String fileName = UUID.randomUUID().toString()+extension;
			filePath = Paths.get(folder+"//"+fileName);
		}
		
		if (!extension.equals(storedFileExtension)) {
			providerImpl.saveProfileImage(filePath.toAbsolutePath().toString());
		}
		
		try {
			Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING );
		} catch (IOException e) {
			message.put("message", "Some problem is occured at server side");
			return ResponseEntity.status(HttpStatusCode.valueOf(500)).body(message);
		}
		
		message.put("message", "Pofile picture successfully saved");
		
		return ResponseEntity.status(HttpStatus.CREATED).body(message);
	}
	
	public ResponseEntity<?> validateMultipartFile(MultipartFile file){
		Map<String, String> responseMessage = new HashMap<>();
				
		int acceptedSize = 3 * 1024 * 1024; 
		
		if(file.isEmpty()) {
			responseMessage.put("mesaage", "Image isze can not be empty");
			return ResponseEntity.badRequest().body(responseMessage);
		}
		
		if (file.getSize() > acceptedSize) {
			responseMessage.put("mesaage", "Image isze should be less that 3 mb");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseMessage);
		}
		return null;
	}
	
	public String generateExtensionForImageFile(MultipartFile file) {
		String fileName = file.getOriginalFilename();
		String extension = "";
		
		if (!fileName.isEmpty() && fileName.contains(".")) {
			extension = fileName.substring(fileName.indexOf("."));
			System.out.println(extension);
		}
		
		if (extension.isEmpty()) {
			String contentType = file.getContentType();
			if (contentType.equalsIgnoreCase("image/jpeg")) {
				extension = ".jpeg";
			}else if (contentType.equalsIgnoreCase("image/png")) {
				extension = ".png";
			}else if (contentType.equalsIgnoreCase("image/webp")) {
				extension = ".webp";
			}else if (contentType.equalsIgnoreCase("image/gif")) {
				extension = ".gif";
			}else if (contentType.equalsIgnoreCase("image/svg+xml")) {
				extension = ".svg+xml";
			}else if (contentType.equalsIgnoreCase("image/avif")) {
				extension = ".avif";
			}else {
				return null;
			}
		}
		
		return extension;
	}
	
	public RegisteredAccountChecker isLoanSeekerOrLoanProviderAccountAlreadyExist(String email) {
		RegisteredAccountChecker registeredAccountChecker = new RegisteredAccountChecker();
		
		if(loanProviderService.getLoanProvider(email) != null) {
			registeredAccountChecker.setLoanProviderExist(true);
			registeredAccountChecker.setLoanSeekerExist(false);
		}
		
		if (providerImpl.getLoanSeekerDetails(email) != null) {
			registeredAccountChecker.setLoanSeekerExist(true);
			registeredAccountChecker.setLoanProviderExist(false);
		}
		
		return registeredAccountChecker;
	}
	
	private class RegisteredAccountChecker{
		public boolean isLoanSeekerExist = false;
		public boolean isLoanProviderExist = false;
		
		public boolean isLoanSeekerExist() {
			return isLoanSeekerExist;
		}

		public void setLoanSeekerExist(boolean isLoanSeekerExist) {
			this.isLoanSeekerExist = isLoanSeekerExist;
		}

		public boolean isLoanProviderExist() {
			return isLoanProviderExist;
		}

		public void setLoanProviderExist(boolean isLoanProviderExist) {
			this.isLoanProviderExist = isLoanProviderExist;
		}
		
	}
}
