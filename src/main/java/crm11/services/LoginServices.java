package crm11.services;

import java.util.List;

import crm11.entity.RoleEntity;
import crm11.entity.UserEntity;
import crm11.repository.RoleRepository;
import crm11.repository.UserRepository;

public class LoginServices {
	private UserRepository userRepository = new UserRepository();
	private RoleRepository roleRepository = new RoleRepository();
	
	public UserEntity checkLogin(String email, String password) {
		List<UserEntity> listUser = userRepository.findByEmailAndPassword(email, password);
		
		if (listUser.size() > 0) {
	        UserEntity entity = listUser.get(0);
	        
	        if (entity.getRole() != null && entity.getRole().getId() > 0) {
	            RoleEntity role = roleRepository.findById(entity.getRole().getId());
	            if (role != null) {
	            	entity.setRole(role);
	            }
	        }
	        return entity;
	    }
	    return null;
	}
}
