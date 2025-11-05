package com.springsecurity.teluskoLearning.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springsecurity.teluskoLearning.entity.Users;

@Repository
public interface UserRepository extends JpaRepository<Users, Integer>{
	
	Optional<Users> findByUserName(String userName);

}
