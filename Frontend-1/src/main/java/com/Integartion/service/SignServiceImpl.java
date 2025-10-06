package com.Integartion.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Integartion.Exception.SignException;
import com.Integartion.Model.Sign;
import com.Integartion.Repository.SignRepository;

@Service
public class SignServiceImpl implements SignService {
	
	@Autowired
	private SignRepository signRepository;
	
	public Sign add(Sign sign) throws SignException {
		if(!sign.getPass().equals(sign.getConfirm_pass())) {
			 throw new SignException("Password and Confirm Password do not match.");
		}
		return sign = signRepository.save(sign);
	}

	@Override
	public List<Sign> findAll() {
		return signRepository.findAll();		
	}


//	public Sign getByEmailAndPassword(String email_id, String pass) throws SignException {
//	    return signRepository.getByEmailAndPassword(email_id, pass)
//	           .orElseThrow(() -> new SignException("User not found with given credentials"));
//	}
	
	@Override
	public Sign getByEmailAndPassword(String email_id, String pass) throws SignException {
	    Sign sign = signRepository.getByEmailAndPassword(email_id, pass);
	    if (sign == null) {
	        throw new SignException("Invalid email or password");
	    }
	    return sign;
	}
	
	
	 @Override
	    public List<Sign> getAllUsers() {
	        // 🟢 Basic version: return all users
	        return signRepository.findAll();

	 }
//	@Override
//	public Sign getByEmailAndPassword(String email_id, String pass) throws SignException {
//	    Sign sign = signRepository.getByEmailAndPassword(email_id, pass);
//	    if (sign == null) {
//	        throw new SignException("Invalid email or password");
//	    }
//	    return sign;
//	}
}
