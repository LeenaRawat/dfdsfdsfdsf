package com.Integartion.Controller;

import java.util.*;

import javax.servlet.http.HttpServletRequest;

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
import com.Integartion.Exception.SignException;
import com.Integartion.JWTUtilClass.JwtUtil;
import com.Integartion.Model.Sign;
import com.Integartion.service.SignService;


@RestController
@CrossOrigin
@RequestMapping("/react")
public class SignController {

    @Autowired
	private SignService signService;
//	  
//	@PostMapping("/SignIn")
//    public ResponseEntity<Sign> createSignIN(@RequestBody Sign sign) throws SignException {
//    	sign = signService.add(sign);
//        return new ResponseEntity<>(sign, HttpStatus.CREATED);
//    }
	
	@PostMapping("/SignIn")
	public ResponseEntity<Map<String, Object>> createSignIN(@RequestBody Sign sign) throws SignException {
	    Sign savedSign = signService.add(sign);

	    Map<String, Object> response = new HashMap<>();
	    response.put("message", "Successfully inserted");
	    response.put("data", savedSign);

	    return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	
	@GetMapping("/allemps")
	public ResponseEntity<List<Sign>> findAll() {
	    List<Sign> list = signService.findAll();
	    System.out.println("====== " + list); // You can view the output in the console
	    return new ResponseEntity<>(list, HttpStatus.OK);
	}
	
	
	@GetMapping("/loginfetch")
	public ResponseEntity<Map<String, Object>> getByEmailAndPassword(
	        @RequestParam("email_id") String email_id, 
	        @RequestParam("pass") String pass) {
	    try {
	        // Validate login
	        Sign sign = signService.getByEmailAndPassword(email_id.trim(), pass.trim());

	        // Generate JWT token
	        String token = JwtUtil.generateToken(email_id.trim());

	        // Prepare response
	        Map<String, Object> response = new HashMap<>();
	        response.put("message", "Login successful");
	        response.put("token", token);
	        response.put("data", sign);

	        return new ResponseEntity<>(response, HttpStatus.OK);

	    } catch (SignException e) {
	        Map<String, Object> errorMap = new HashMap<>();
	        errorMap.put("error", "Login failed: " + e.getMessage());
	        return new ResponseEntity<>(errorMap, HttpStatus.UNAUTHORIZED);
	    }
	}

	
	 @GetMapping("/secure-data")
	    public String secureData() {
	        return "You have accessed secured API!";
	    }
//	@GetMapping("/users")
//	public ResponseEntity<?> getAllUsers(HttpServletRequest request) {
//	    String email = (String) request.getAttribute("email");
//	    // you can even check role/permissions here
//	    return ResponseEntity.ok(signService.getAllUsers());
//	}
//	
	
	
//	@GetMapping("/loginfetch")
//	public ResponseEntity<Map<String, Object>> getByEmailAndPassword(@RequestParam("email_id") String email_id, @RequestParam("pass") String pass) {
//	    try {
//	        // Validate login using email and password
//	        Sign sign = signService.getByEmailAndPassword(email_id.trim(), pass.trim());
//
//	        Map<String, Object> response = new HashMap<>();
//	        response.put("message", "Login successful");
//	        response.put("data", sign);
//	        return new ResponseEntity<>(response, HttpStatus.OK);
//	        
//	    } catch (SignException e) {
//	        Map<String, Object> errorMap = new HashMap<>();
//	        errorMap.put("error", "Login failed: " + e.getMessage());
//	        return new ResponseEntity<>(errorMap, HttpStatus.NOT_FOUND);
//	    }
//	}
}