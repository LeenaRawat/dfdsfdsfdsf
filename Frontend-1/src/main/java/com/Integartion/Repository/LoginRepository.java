package com.Integartion.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Integartion.Model.Login;

public interface LoginRepository extends JpaRepository<Login, Integer> {
	
	//public Login save(Login login);

}

