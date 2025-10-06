package com.Integartion.service;

import java.util.List;


import com.Integartion.Exception.SignException;
import com.Integartion.Model.Sign;


public interface SignService {
	
	Sign add(Sign sign) throws SignException;

	List<Sign> findAll();

	Sign getByEmailAndPassword(String email_id, String pass) throws SignException;

   // List<Sign> getAllUsers(String email);  // new method with email
    List<Sign> getAllUsers();



	
}
