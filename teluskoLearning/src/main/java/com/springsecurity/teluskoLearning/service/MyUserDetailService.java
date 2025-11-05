package com.springsecurity.teluskoLearning.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.springsecurity.teluskoLearning.entity.UserPrincipal;
import com.springsecurity.teluskoLearning.entity.Users;
import com.springsecurity.teluskoLearning.repo.UserRepository;

@Service
public class MyUserDetailService implements UserDetailsService{
	
	@Autowired
	private UserRepository repo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
//		Users user = repo.findByUserName(username);
//		if(user == null) {
//			System.out.println("User not Found");
//			throw new UsernameNotFoundException("User not Found");
//		}
		System.out.println("Inside MyUserDetailService : UserName- "+username);
		Users user = repo.findByUserName(username).orElseThrow(()->new UsernameNotFoundException("User not found"));
		return new UserPrincipal(user);
	}

}
