package project.user.management.service;

import java.util.List;

import project.user.management.dto.UsersRequestDto;
import project.user.management.dto.UsersResponseDto;
import project.user.management.entity.Users;

public interface UsersService {

	String register(UsersResponseDto user);
	UsersRequestDto searchUser(Long id);
	List<UsersRequestDto> viewAllUsers();
	String updateUser(Users user);
	String deleteUser(Long id);
}
