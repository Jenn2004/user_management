package project.user.management.service;

import java.util.List;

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
	public String register(UsersResponseDto user) {
		return "User registered successfully";
	}

	@Override
	public UsersRequestDto searchUser(Long id) {
		
		return null;
	}

	@Override
	public List<UsersRequestDto> viewAllUsers() {
	
		return null;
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
