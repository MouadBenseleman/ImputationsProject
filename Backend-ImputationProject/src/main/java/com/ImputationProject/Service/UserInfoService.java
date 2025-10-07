package com.ImputationProject.Service;

import java.util.Collection;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ImputationProject.Repository.ChefProjetRepository;
import com.ImputationProject.Repository.EmployeRepository;
import com.ImputationProject.Repository.UserRepository;
import com.ImputationProject.model.ChefProjet;
import com.ImputationProject.model.Employe;
import com.ImputationProject.model.User;




@Service
public class UserInfoService implements UserDetailsService {

    @Autowired
    private UserRepository repository;
    
    @Autowired
    private ChefProjetRepository repos ;
    
    @Autowired
    private EmployeRepository employeRepository;

    @Autowired
    private PasswordEncoder encoder;
    
    @Autowired
    private JwtService jwtService;
    
    
    

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDetails userDetails = null;

        Optional<User> userDetail = repository.findByUsername(username);
        if (userDetail.isPresent()) {
            userDetails = new UserInfoDetails(userDetail.get());
        } else {
            Optional<ChefProjet> chefProjetDetail = repos.findByUsername(username);
            if (chefProjetDetail.isPresent()) {
                userDetails = new UserInfoDetails(chefProjetDetail.get());
            } else {
                Optional<Employe> employeDetail = employeRepository.findByUsername(username);
                if (employeDetail.isPresent()) {
                    userDetails = new UserInfoDetails(employeDetail.get());
                }
            }
        }

        if (userDetails == null) {
            throw new UsernameNotFoundException("User not found " + username);
        }

        return userDetails;
    }
    


	public Collection<User> getUsers() {
		
		return repository.findAll();
	}
	
	 public Optional<User> getUserById(Long id) {
	        return repository.findById(id);
	    }

	    public User createUser(User user) {
	    	user.setPassword(encoder.encode(user.getPassword()));
	        return repository.save(user);
	    }

	    public User updateUser(Long id, User User) {
	        User user = getUserById(id).get();
	        user.setUsername(User.getUsername());
	        user.setEmail(User.getEmail());
	        user.setPassword(encoder.encode(user.getPassword()));
	        user.setRole(User.getRole());
	     
	        return repository.save(user);
	    }

	    public void deleteUser(Long id) {
	      
	        repository.deleteById(id);
	    }


}

