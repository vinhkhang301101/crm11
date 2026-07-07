package crm11.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import crm11.config.MysqlConfig;
import crm11.entity.JobEntity;

public class JobRepository {
	public List<JobEntity> findAll() {
		List<JobEntity> listJob = new ArrayList<JobEntity>();
		
		String query = "SELECT *\n"
				+ "FROM jobs";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				JobEntity jobEntity = new JobEntity();
				jobEntity.setId(resultSet.getInt("id"));
				jobEntity.setName(resultSet.getString("name"));
				jobEntity.setStartDate(resultSet.getString("start_date"));
				jobEntity.setEndDate(resultSet.getString("end_date"));
				
				listJob.add(jobEntity);
			}
			
		} catch (Exception e) {
			System.out.println("Error findAll" + e.getMessage());
		}
		
		return listJob;
	}
	
	public JobEntity findById(int id) {
		JobEntity jobEntity = new JobEntity();
		
		String query = "SELECT *\n"
				+ "FROM jobs\n"
				+ "WHERE id = ?";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setInt(1, id);
			
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				jobEntity = new JobEntity();
				jobEntity.setId(resultSet.getInt("id"));
				jobEntity.setName(resultSet.getString("name"));
				jobEntity.setStartDate(resultSet.getString("start_date"));
				jobEntity.setEndDate(resultSet.getString("end_date"));
			}
		} catch (Exception e) {
			System.out.println("Error findById" + e.getMessage());
		}
		
		return jobEntity;
	}
	
	public int addJob(JobEntity jobEntity) {
		int count = 0;
		
		String query = "INSERT INTO jobs (name, start_date, end_date)\n"
				+ "VALUES (?, ?, ?)";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			
			statement.setString(1, jobEntity.getName());
			statement.setString(2, jobEntity.getStartDate());
			statement.setString(3, jobEntity.getEndDate());
			
			count = statement.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error query" + e.getMessage());
		}
		
		return count;
	}
	
	public int deleteById(JobEntity jobEntity) {
		int count = 0;
		
		String query = "DELETE FROM jobs WHERE id = ?";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			
			statement.setInt(1, jobEntity.getId());
			
			count = statement.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error deleteById " + e.getMessage());
		}
		
		return count;
	}
	
	public int updateById(JobEntity jobEntity) {
		int count = 0;
		
		String query = "UPDATE jobs\n"
				+ "SET name = ?, start_date = ?, end_date = ?\n"
				+ "WHERE id = ?";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			
			statement.setString(1, jobEntity.getName());
			statement.setString(2, jobEntity.getStartDate());
			statement.setString(3, jobEntity.getEndDate());
			statement.setInt(4, jobEntity.getId());
			
			count = statement.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error updateById " + e.getMessage());
		}
		
		return count;
	}
}
