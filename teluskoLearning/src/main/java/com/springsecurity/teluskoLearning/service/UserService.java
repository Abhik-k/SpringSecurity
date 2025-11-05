package com.springsecurity.teluskoLearning.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.springsecurity.teluskoLearning.entity.Users;
import com.springsecurity.teluskoLearning.repo.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private JWTService jwtService;
	@Autowired
	private AuthenticationManager authenticationManager;
	
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
	
	public Users registerUser(Users user) {
		user.setPassword(encoder.encode(user.getPassword()));
		return userRepository.save(user);
	}
	
	public String verify(Users user) {
				Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getuserName(), user.getPassword()));
		
		if(authenticate.isAuthenticated()) {
			return jwtService.generateToken(user.getuserName());
//			return "User Logged in Successfully";
		}
		return "Failed to Login, Please check username and password";
	}

}
