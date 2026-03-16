package com.example.usermanagement.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.example.usermanagement.model.User;

@Service
public class UserService {

	private List<User> users=new ArrayList<>();
	private Long nextId=1L;
	 // Create User
	public User saveUser(User user) {
		if(user.getId()==null) {
			user.setId(nextId++);
		}
		users.removeIf(u->u.getId().equals(user.getId()));
		users.add(user);
		return user;
	}
	 // Get all users
	public List<User> getAllUsers() {
	        return users;
	    }
	// Get user by ID
	public Optional<User> getUserById(Long id){
		return users.stream().filter(u->u.getId().equals(id)).findFirst();
	}
	// Delete user
	public boolean deleteUser(Long id) {
	        return users.removeIf(u -> u.getId().equals(id));
	    }
}
