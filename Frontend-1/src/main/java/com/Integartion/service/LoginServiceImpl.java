package com.Integartion.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Integartion.Exception.LoginException;
import com.Integartion.Model.Login;
import com.Integartion.Repository.LoginRepository;

@Service
public class LoginServiceImpl implements LoginService {

	@Autowired
	private LoginRepository loginRepo;

	@Override
	public Login add(Login login) throws LoginException {
		return login = loginRepo.save(login);

	}

}
