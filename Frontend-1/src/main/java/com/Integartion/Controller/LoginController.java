package com.Integartion.Controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Integartion.Exception.LoginException;
import com.Integartion.Exception.SignException;
import com.Integartion.Model.Login;
import com.Integartion.Model.Sign;
import com.Integartion.service.LoginService;
import com.Integartion.service.SignService;

@RestController
@CrossOrigin
@RequestMapping("/react")
public class LoginController {

	@Autowired
	private LoginService loginService;

//    @PostMapping("/login")
//    public ResponseEntity<Login> createEmployee(@RequestBody Login login) throws LoginException {
//        login = loginService.add(login);
//        return new ResponseEntity<>(login, HttpStatus.CREATED);
//    }

	@PostMapping("/login")
	public ResponseEntity<Map<String, Object>> createEmployee(@RequestBody Login login) throws LoginException {
		Login savedLogin = loginService.add(login);

		Map<String, Object> response = new HashMap<>();
		response.put("message", "Successfully inserted");
		response.put("data", savedLogin);

		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

}
