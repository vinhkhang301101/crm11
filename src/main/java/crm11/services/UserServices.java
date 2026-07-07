package crm11.services;

import java.util.List;

import crm11.entity.RoleEntity;
import crm11.entity.UserEntity;
import crm11.repository.RoleRepository;
import crm11.repository.UserRepository;

public class UserServices {
	private UserRepository userRepository = new UserRepository();
	private RoleRepository roleRepository = new RoleRepository();
	
	public List<UserEntity> getAllUsers() {
		return userRepository.findAll();
	}
	
	public UserEntity getUsersById(int id) {
		return userRepository.findById(id);
	}
	
	public List<RoleEntity> getAllRole() {
		return roleRepository.findAll();
	}
	
	public String insertUser(UserEntity userEntity) {
		String message = "Insert fail!";
		int count = userRepository.addUser(userEntity);
		if(count > 0) {
			message = "Insert success!";
		}
		
		return message;
	}
	
	public String deleteUserById(UserEntity userEntity) {
		String message = "Failed!";
		
		int count = userRepository.deleteUserById(userEntity);
		if(count > 0) {
			message = "Success!";
		}
		
		return message;
	}
	
	public String updateUserById(UserEntity userEntity) {
		String message = "Failed!";
		
		int count = userRepository.updateUserById(userEntity);
		if(count > 0) {
			message = "Success!";
		}
		
		return message;
	}
}
