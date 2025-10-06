package com.Integartion.service;

import com.Integartion.Exception.LoginException;
import com.Integartion.Exception.SignException;
import com.Integartion.Model.Login;
import com.Integartion.Model.Sign;

public interface LoginService {

	Login add(Login login) throws LoginException;

	
}