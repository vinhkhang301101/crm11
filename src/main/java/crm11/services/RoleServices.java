package crm11.services;

import crm11.entity.RoleEntity;
import crm11.repository.RoleRepository;

public class RoleServices {
	private RoleRepository roleRepository = new RoleRepository();
	
	public RoleEntity getRoleById(int id) {
		return roleRepository.findById(id);
	}
	
	public String insertRole(RoleEntity roleEntity) {
		String message = "Insert failed!";
		int count = roleRepository.addRole(roleEntity);
		
		if(count > 0) {
			message = "Insert success!";
		}
		
		return message;
	}
	
	public String updateRole(RoleEntity roleEntity) {
		String message = "Insert failed!";
		int count = roleRepository.updateById(roleEntity);
		
		if(count > 0) {
			message = "Insert success!";
		}
		
		return message;
	}
	
	public String deleteRole(RoleEntity roleEntity) {
		String message = "Insert failed!";
		int count = roleRepository.deleteById(roleEntity);
		
		if(count > 0) {
			message = "Insert success!";
		}
		
		return message;
	}
}
