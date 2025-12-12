package com.example.eventDkc.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.eventDkc.dto.UserDto;
import com.example.eventDkc.entities.User;
import com.example.eventDkc.register.RegistrationRequest;
import com.example.eventDkc.services.UserService;

@RestController
@RequestMapping("/api/user")
@CrossOrigin
public class UserRESTController {
	@Autowired
	UserService userService ;
	
	@RequestMapping(method = RequestMethod.GET)
	public List<UserDto> getAllUser() {
		return userService.getAllUser();
	}
	
	@RequestMapping(value="/{id}",method = RequestMethod.GET) 
	public UserDto getUserById(@PathVariable("id") Long id) { 
		return userService.getUser(id); 
		} 
	
	@RequestMapping(method = RequestMethod.POST) 
	public UserDto createUser(@RequestBody UserDto user) { 
		return userService.saveUser(user); 
		} 
	
	@RequestMapping(method = RequestMethod.PUT) 
	public UserDto updateUser(@RequestBody UserDto user) { 
		return userService.updateUser(user); 
		}
	
	@RequestMapping(value="/{id}",method = RequestMethod.DELETE) 
	public void deleteUser(@PathVariable("id") Long id) { 
	userService.deleteUserById(id); 
	}
	
	@PostMapping("/register")
	public User register(@RequestBody RegistrationRequest request) {
		return userService.registerUser(request) ;
	}

}
