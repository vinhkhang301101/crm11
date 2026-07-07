package crm11.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import crm11.config.MysqlConfig;
import crm11.entity.RoleEntity;

public class RoleRepository {
	public RoleEntity findById(int id) {
		RoleEntity roleEntity = new RoleEntity();
		
		String query = "SELECT *\n"
				+ "FROM roles\n"
				+ "WHERE id = ?";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setInt(1, id);
			
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				roleEntity = new RoleEntity();
				roleEntity.setId(resultSet.getInt("id"));
				roleEntity.setName(resultSet.getString("name"));
				roleEntity.setDescription(resultSet.getString("description"));
			}
		} catch (Exception e) {
			System.out.println("Error findById" + e.getMessage());
			e.printStackTrace();
		}
		
		return roleEntity;
	}
	
	public List<RoleEntity> findAll() {
		List<RoleEntity> listRole = new ArrayList<RoleEntity>();
		
		String query = "SELECT *\n"
				+ "FROM roles";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				RoleEntity roleEntity = new RoleEntity();
				roleEntity.setId(resultSet.getInt("id"));
				roleEntity.setName(resultSet.getString("name"));
				roleEntity.setDescription(resultSet.getString("description"));;
				
				listRole.add(roleEntity);
			}
		} catch (Exception e) {
			System.out.println("Error findAll" + e.getMessage());
		}
		
		return listRole;
	}
	
	public int addRole(RoleEntity roleEntity) {
		int count = 0;
		
		String query = "INSERT INTO roles(name, description)\n"
				+ "VALUES(?, ?)";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			
			statement.setString(1, roleEntity.getName());
			statement.setString(2, roleEntity.getDescription());
			
			count = statement.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error query" + e.getMessage());
		}
		
		return count;
	}
	
	public int updateById(RoleEntity roleEntity) {
		int count = 0;
		
		String query = "UPDATE roles\n"
				+ "SET name = ?, description = ?\n"
				+ "WHERE id = ?";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			
			statement.setString(1, roleEntity.getName());
			statement.setString(2, roleEntity.getDescription());
			statement.setInt(3, roleEntity.getId());
			
			count = statement.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error updateById" + e.getMessage());
		}
		
		return count;
	}
	
	public int deleteById(RoleEntity roleEntity) {
		int count = 0;
		
		String query = "DELETE FROM roles WHERE id = ?";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			
			statement.setInt(1, roleEntity.getId());
			
			count = statement.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error deleteById" + e.getMessage());
		}
		
		return count;
	}
}
