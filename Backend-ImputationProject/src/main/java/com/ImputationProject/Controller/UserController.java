package com.ImputationProject.Controller;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ImputationProject.Service.JwtService;
import com.ImputationProject.Service.UserInfoService;

import com.ImputationProject.model.*;


@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")

public class UserController {
	
	
	 @Autowired
	 @Qualifier("userInfoService")
	    private UserInfoService service;


	    @Autowired
	    private JwtService jwtService;

	    @Autowired
	    private AuthenticationManager authenticationManager;
	    
	    
	    @GetMapping("/allUsers")
	    public Collection<User> getAllUsers() {
	        return service.getUsers();
	    }
	    

	    @GetMapping("/welcome")
	    public String welcome() {
	        return "Welcome this endpoint is not secure";
	    }

	    
	    @PostMapping
	    public User addNewUser(@RequestBody User userInfo) {
	        return service.createUser(userInfo);
	    }
	    
	    @PutMapping("/{id}")
	    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
	        return ResponseEntity.ok(service.updateUser(id, user));
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
	        service.deleteUser(id);
	        return ResponseEntity.noContent().build();
	    }
	    

	    @GetMapping("/UserProfile")
	    @PreAuthorize("hasAuthority('ROLE_USER')")
	    public String userProfile() {
	        return "Welcome to User Profile";
	    }
	    
	    @GetMapping("/EmployeProfile")
	    @PreAuthorize("hasAuthority('ROLE_EMPLOYE')")
	    public String EmployeProfile() {
	        return "Welcome to Employe Profile";
	    }
	    
	    @GetMapping("/ChefProfile")
	    @PreAuthorize("hasAuthority('ROLE_CHEF_PROJET')")
	    public String chefProfile() {
	        return "Welcome to Chef De Projet Profile";
	    }

	    @GetMapping("/adminProfile")
	    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
	    public String adminProfile() {
	        return "Welcome to Admin Profile";
	    }

	    @PostMapping("/generateToken")
	    public String authenticateAndGetToken(@RequestBody AuthRequest authRequest) {
	        try {
	            Authentication authentication = authenticationManager.authenticate(
	                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
	            );
	            if (authentication.isAuthenticated()) {
	                String token = jwtService.generateToken(authRequest.getUsername());
	                System.out.println("Token generated for user: " + authRequest.getUsername());
	                return token;
	            } else {
	                throw new UsernameNotFoundException("Invalid user request!");
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	            throw new UsernameNotFoundException("Invalid user request!");
	        }
	    }

}
