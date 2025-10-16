package com.app.boarding.Controller;

import org.springframework.http.HttpHeaders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.app.boarding.Config.JwtUtil;
import com.app.boarding.Model.LoginRequestModel;

@RestController
public class LoginRequestController {
	
	@Autowired
    private AuthenticationManager authenticationManager;
	@Autowired
	private JwtUtil jwtUtil;
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequestModel request) {
		authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(request.getUserName(),request.getPassword())
				);
	String token = jwtUtil.generateToken(request.getUserName());

	return ResponseEntity.ok()	
            .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
            .body("Login Successful, the token is : "+token);
	}
}