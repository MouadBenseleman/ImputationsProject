package com.ImputationProject.Controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ImputationProject.Repository.UserRepository;
import com.ImputationProject.Service.AuthentificationService;
import com.ImputationProject.Service.JwtService;
import com.ImputationProject.Service.UserInfoDetails;
import com.ImputationProject.Service.UserInfoService;
import com.ImputationProject.model.AuthRequest;
import com.ImputationProject.model.AuthenticationResponse;
import com.ImputationProject.model.User;
import org.springframework.security.core.AuthenticationException;

import lombok.Data;
import com.ImputationProject.Service.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController


public class AuthenticationController {
 
	@Autowired
    private  AuthentificationService authenticationService;

    public AuthenticationController(AuthentificationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
    public ResponseEntity<ResponseEntity<?>> registrer(@RequestBody User request){

        return ResponseEntity.ok(authenticationService.registrer(request));
    }
    @PostMapping("/login")
    public ResponseEntity<ResponseEntity<?>> login(@RequestBody User request){
        return ResponseEntity.ok(authenticationService.authenticate(request));
    }
	
	


}