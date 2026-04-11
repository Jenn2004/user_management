package project.user.management.service;

import java.util.List;
import java.util.stream.Collectors;


import org.springframework.stereotype.Service;

import project.user.management.dto.UsersRequestDto;
import project.user.management.dto.UsersResponseDto;
import project.user.management.entity.Users;
import project.user.management.repository.UsersRepository;

@Service
public class UsersServiceImplementation implements UsersService{

	UsersRepository repo;
	public UsersServiceImplementation(UsersRepository repo) {
		super();
		this.repo = repo;
	}

	@Override
	public String register(UsersRequestDto userDto) {
		Users user = new Users();
		user.setUsername(userDto.getUsername());
		user.setEmail(userDto.getEmail());
		user.setPassword(userDto.getPassword());
		user.setMobile(userDto.getMobile());
		user.setDob(userDto.getDob());
		user.setGender(userDto.getGender());
		user.setAddress(userDto.getAddress());
		user.setDpUrl(userDto.getDpUrl());
		repo.save(user);
		
		return "User registered successfully";
	}

	@Override
	public UsersResponseDto searchUser(Long id) {
		Users user = repo.findById(id).get();
		UsersResponseDto userDto = new UsersResponseDto();
		userDto.setUsername(user.getUsername());
		userDto.setEmail(user.getEmail());
		userDto.setMobile(user.getMobile());
		userDto.setDob(user.getDob());
		userDto.setGender(user.getGender());
		userDto.setAddress(user.getAddress());
		userDto.setDpUrl(user.getDpUrl());
		
		return userDto;
	}

	@Override
	public List<UsersResponseDto> viewAllUsers() {
	 
	    return repo.findAll()
	    .stream()
	    .map(user-> {
	    	    UsersResponseDto dto = new UsersResponseDto();
	    	    dto.setUsername(user.getUsername());
	    	    dto.setEmail(user.getEmail());
	    	    dto.setMobile(user.getMobile());
	    	    dto.setDob(user.getDob());
	    	    dto.setGender(user.getGender());
	    	    dto.setAddress(user.getAddress());
	    	    dto.setDpUrl(user.getDpUrl());
	    	    return dto;
	    	    
	    })
	    .collect(Collectors.toList());
	    
	    
	}

	@Override
	public String updateUser(Users user) {
		repo.save(user);
		return "updated user details";
	}

	@Override
	public String deleteUser(Long id) {
		repo.deleteById(id);
		return "User deleted successfully";
	}
	
}
