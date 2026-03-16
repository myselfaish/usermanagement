package com.example.usermanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation;
import org.springframework.web.bind.annotation.*;

import com.example.usermanagement.model.User;
import com.example.usermanagement.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	private UserService userService;
	
	@PostMapping
	public ResponseEntity<?> createUser(@RequestBody(required=true) User user){
		if(user==null||user.getName()==null) {
			return ResponseEntity.badRequest().body("User data is required");
		}
		User savedUser=userService.saveUser(user);
		return ResponseEntity.ok(savedUser);
		
	}
	
	  @GetMapping
	    public ResponseEntity<List<User>> getAllUsers() {
	        return ResponseEntity.ok(userService.getAllUsers());
	    }
	  
	  @GetMapping("{id}")
	  public ResponseEntity<User> getUserById(@PathVariable Long id){
		  return userService.getUserById(id)
				  .map(ResponseEntity::ok)
				  .orElse(ResponseEntity.notFound().build());
	  }
	  
	  @PutMapping("{id}")
	  public ResponseEntity<User> updateUser(@PathVariable Long id,@RequestBody User user){
		  return userService.getUserById(id)
				  .map(exitingUser->{
					  exitingUser.setName(user.getName());
					  exitingUser.setEmail(user.getEmail());
					  User updatedUser=userService.saveUser(exitingUser);
					  return ResponseEntity.ok(updatedUser);
				  }).orElse(ResponseEntity.notFound().build());
	  }
	  
	  @DeleteMapping("{id}")
	  public ResponseEntity<String> deleteUser(@PathVariable Long id){
		  boolean removed=userService.deleteUser(id);
				  if(removed) {
					  return ResponseEntity.ok("User deleted successfully");
				  }else
				  {
					  return ResponseEntity.notFound().build();
				  }
	  }
}
