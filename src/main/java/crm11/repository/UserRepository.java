package crm11.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import crm11.config.MysqlConfig;
import crm11.entity.RoleEntity;
import crm11.entity.UserEntity;

//Nơi quản lý và thực hiện tất cả câu truy vấn liên quan tới bảng user
public class UserRepository {
	//select <=> find
	//where <=> by
	public List<UserEntity> findByEmailAndPassword(String email, String password) {
		List<UserEntity> listUser = new ArrayList<UserEntity>();
		String query = "SELECT * FROM users WHERE email = ? AND password = ?";
		Connection connection = MysqlConfig.getConnection();
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setString(1, email);
			statement.setString(2, password);
			
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				UserEntity userEntity = new UserEntity();
				userEntity.setId(resultSet.getInt("id"));
				userEntity.setEmail(resultSet.getString("email"));
				
				RoleEntity roleEntity = new RoleEntity();
				roleEntity.setId(resultSet.getInt("role_id"));
				
				userEntity.setRole(roleEntity);
				
				listUser.add(userEntity);
			}
		} catch (Exception e) {
			System.out.println("Error query " + e.getMessage());
			e.printStackTrace();
		}
		
		return listUser;
	}
	
	public List<UserEntity> findAll() {
		List<UserEntity> lisUsers = new ArrayList<UserEntity>();
		
		String query = "SELECT *\n"
				+ "FROM users u\n"
				+ "JOIN roles r ON u.role_id = r.id";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				UserEntity userEntity = new UserEntity();
				userEntity.setId(resultSet.getInt("id"));
				userEntity.setEmail(resultSet.getString("email"));
				userEntity.setFullname(resultSet.getString("fullname"));
				userEntity.setAvatar(resultSet.getString("avatar"));
				
				RoleEntity roleEntity = new RoleEntity();
				roleEntity.setId(resultSet.getInt("id"));
				roleEntity.setName(resultSet.getString("name"));
				
				userEntity.setRole(roleEntity);
				
				lisUsers.add(userEntity);
			}
		} catch (Exception e) {
			System.out.println("Error findAll: " + e.getMessage());
		}
		
		return lisUsers; 
	}
	
	public UserEntity findById(int id) {
		UserEntity userEntity = new UserEntity();
		
		String query = "SELECT *\n"
				+ "FROM users\n"
				+ "WHERE id = ?";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setInt(1, id);
			
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				userEntity = new UserEntity();
				userEntity.setId(resultSet.getInt("id"));
				userEntity.setFullname(resultSet.getString("fullname"));
				userEntity.setAvatar(resultSet.getString("avatar"));
				userEntity.setEmail(resultSet.getString("email"));
				userEntity.setPassword(resultSet.getString("password"));
				userEntity.setPhone(resultSet.getString("phone"));
				
				RoleEntity roleEntity = new RoleEntity();
				roleEntity.setId(resultSet.getInt("role_id"));
				
				userEntity.setRole(roleEntity);
			}
		} catch (Exception e) {
			System.out.println("Error findById" + e.getMessage());
		}
		
		return userEntity;
	}
	
	public int addUser(UserEntity userEntity) {
		int count = 0;
		
		String query = "INSERT INTO users (fullname, email, password, phone, role_id)\n"
				+ "VALUES (?, ?, ?, ?, ?)";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			
			statement.setString(1, userEntity.getFullname());
			statement.setString(2, userEntity.getEmail());
			statement.setString(3, userEntity.getPassword());
			statement.setString(4, userEntity.getPhone());
			statement.setInt(5, userEntity.getRole().getId());
			
			count = statement.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error addUser " + e.getMessage());
		}
		
		return count;
	}
	
	public int deleteUserById(UserEntity userEntity) {
		int count = 0;
		
		String query = "DELETE FROM users WHERE id = ?";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			
			statement.setInt(1, userEntity.getId());
			
			count = statement.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error deleteUserById " + e.getMessage());
		}
		
		return count;
	}
	
	public int updateUserById(UserEntity userEntity) {
		int count = 0;
		
		String query = "UPDATE users\n"
				+ "SET fullname = ?, email = ?, phone = ?, role_id = ?\n"
				+ "WHERE id = ?";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			
			statement.setString(1, userEntity.getFullname());
			statement.setString(2, userEntity.getEmail());
			statement.setString(3, userEntity.getPhone());
			statement.setInt(4, userEntity.getRole().getId());
			statement.setInt(5, userEntity.getId());
			
			count = statement.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error updateUserById " + e.getMessage());
		}
		
		return count;
	}
	
//	public void 
}
