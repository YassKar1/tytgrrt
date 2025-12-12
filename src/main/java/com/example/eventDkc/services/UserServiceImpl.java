package com.example.eventDkc.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.eventDkc.dto.UserDto;
import com.example.eventDkc.entities.Role;
import com.example.eventDkc.entities.User;
import com.example.eventDkc.exception.EmailAlreadyExistsException;
import com.example.eventDkc.register.RegistrationRequest;
import com.example.eventDkc.repositories.RoleRepository;
import com.example.eventDkc.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	ModelMapper modelMapper ;
	
	@Autowired
	UserRepository userRepository ;
	
	@Autowired
	BCryptPasswordEncoder bCryptPasswordEncoder ;
	
	@Autowired 
	private RoleRepository roleRepository;

	@Override
	public UserDto saveUser(UserDto user) {
		// TODO Auto-generated method stub
		return this.convertEntityToDto(userRepository.save(this.convertDtoToEntity(user)));
	}

	@Override
	public UserDto updateUser(UserDto user) {
		// TODO Auto-generated method stub
		return this.convertEntityToDto(userRepository.save(this.convertDtoToEntity(user)));
	}

	@Override
	public void deleteUser(UserDto user) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteUserById(Long id) {
		// TODO Auto-generated method stub
		userRepository.deleteById(id);
	}

	@Override
	public UserDto getUser(Long id) {
		// TODO Auto-generated method stub
		return convertEntityToDto(userRepository.findById(id).get());
	}

	@Override
	public List<UserDto> getAllUser() {
		// TODO Auto-generated method stub
		return userRepository.findAll().stream()
				.map(this::convertEntityToDto)
				.collect(Collectors.toList());
	}

	@Override
	public UserDto convertEntityToDto(User user) {
		// TODO Auto-generated method stub
		UserDto userDto = modelMapper.map(user, UserDto.class);
		return userDto;
	}

	@Override
	public User convertDtoToEntity(UserDto userDto) {
		// TODO Auto-generated method stub
		User user = new User();
		user = modelMapper.map(userDto, User.class);
		return user;
	}

	@Override
	public User registerUser(RegistrationRequest request) {
		// TODO Auto-generated method stub
		Optional<User> optionaluser = userRepository.findByEmail(request.getEmail());
		if(optionaluser.isPresent())
			throw new EmailAlreadyExistsException("Email déjà existant !");
				
		User newUser = new User();
			newUser.setUsername(request.getUsername());
			newUser.setEmail(request.getEmail());
			newUser.setPassword(bCryptPasswordEncoder.encode(request.getPassword())) ;
			userRepository.save(newUser);
			
		Role roleUser = roleRepository.findByNomRole("USER");
		newUser.setRole(roleUser);
		
		return userRepository.save(newUser);
	}

	@Override
	public User findUserByUsername(String username) {
		return userRepository.findByUsername(username)
	            .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
	}
}