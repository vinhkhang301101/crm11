package crm11.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import crm11.config.MysqlConfig;
import crm11.entity.JobEntity;
import crm11.entity.StatusEntity;
import crm11.entity.TaskEntity;
import crm11.entity.UserEntity;

public class TaskRepository {
	public List<TaskEntity> findAllTask() {
		List<TaskEntity> listTask = new ArrayList<TaskEntity>();
		
		String query = "SELECT t.id AS task_id, \n"
				+ "t.name AS task_name, \n"
				+ "t.start_date AS start_date, \n"
				+ "t.end_date AS end_date, \n"
				+ "j.id AS job_id, \n"
				+ "j.name AS job_name, \n"
				+ "u.id AS user_id, \n"
				+ "u.fullname AS fullname, \n"
				+ "s.id AS status_id, \n"
				+ "s.name AS status_name\n"
				+ "FROM tasks t\n"
				+ "JOIN jobs j ON t.job_id = j.id\n"
				+ "JOIN users u ON t.user_id = u.id\n"
				+ "JOIN status s ON t.status_id = s.id";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				TaskEntity taskEntity = new TaskEntity();
				taskEntity.setId(resultSet.getInt("task_id"));
				taskEntity.setTaskName(resultSet.getString("task_name"));
				taskEntity.setStartDate(resultSet.getString("start_date"));
				taskEntity.setEndDate(resultSet.getString("end_date"));
				
				JobEntity jobEntity = new JobEntity();
				jobEntity.setName(resultSet.getString("job_name"));
				
				taskEntity.setJob(jobEntity);
				
				UserEntity userEntity = new UserEntity();
				userEntity.setId(resultSet.getInt("user_id"));  
				userEntity.setFullname(resultSet.getString("fullname"));
				
				taskEntity.setUser(userEntity);
				
				StatusEntity statusEntity = new StatusEntity();
				statusEntity.setName(resultSet.getString("status_name"));
				
				taskEntity.setStatus(statusEntity);
				
				listTask.add(taskEntity);
			}
			
		} catch (Exception e) {
			System.out.println("Error findAllTask " + e.getMessage());
		}
		
		return listTask;
	}
	
	public TaskEntity findByTaskId(int id) {
		TaskEntity taskEntity = new TaskEntity();
		
		String query = "SELECT t.id AS task_id, \n"
				+ "t.name AS task_name, \n"
				+ "t.start_date AS start_date, \n"
				+ "t.end_date AS end_date, \n"
				+ "j.id AS job_id, \n"
				+ "j.name AS job_name, \n"
				+ "u.id AS user_id, \n"
				+ "u.fullname AS fullname, \n"
				+ "s.id AS status_id, \n"
				+ "s.name AS status_name\n"
				+ "FROM tasks t\n"
				+ "JOIN jobs j ON t.job_id = j.id\n"
				+ "JOIN users u ON t.user_id = u.id\n"
				+ "JOIN status s ON t.status_id = s.id\n"
				+ "WHERE t.id = ?";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setInt(1, id);
			
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				taskEntity = new TaskEntity();
				taskEntity.setId(resultSet.getInt("task_id"));
				taskEntity.setTaskName(resultSet.getString("task_name"));
				taskEntity.setStartDate(resultSet.getString("start_date"));
				taskEntity.setEndDate(resultSet.getString("end_date"));
				
				JobEntity jobEntity = new JobEntity();
				jobEntity.setId(resultSet.getInt("job_id"));
				jobEntity.setName(resultSet.getString("job_name"));
				
				taskEntity.setJob(jobEntity);
				
				UserEntity userEntity = new UserEntity();
				userEntity.setId(resultSet.getInt("user_id"));
				userEntity.setFullname(resultSet.getString("fullname"));
				
				taskEntity.setUser(userEntity);
				
				StatusEntity statusEntity = new StatusEntity();
				statusEntity.setId(resultSet.getInt("status_id"));
				statusEntity.setName(resultSet.getString("status_name"));
				
				taskEntity.setStatus(statusEntity);
			}
		} catch (Exception e) {
			System.out.println("Error findById " + e.getMessage());
		}
		
		return taskEntity;
	}
	
	public List<TaskEntity> findByUserId(UserEntity userEntity) {
		List<TaskEntity> listTask = new ArrayList<TaskEntity>();
		
		String query = "SELECT t.id AS task_id, \n"
				+ "t.name AS task_name, \n"
				+ "t.start_date AS start_date, \n"
				+ "t.end_date AS end_date, \n"
				+ "j.id AS job_id, \n"
				+ "j.name AS job_name, \n"
				+ "u.id AS user_id, \n"
				+ "u.fullname AS fullname, \n"
				+ "s.id AS status_id, \n"
				+ "s.name AS status_name\n"
				+ "FROM tasks t\n"
				+ "JOIN jobs j ON t.job_id = j.id\n"
				+ "JOIN users u ON t.user_id = u.id\n"
				+ "JOIN status s ON t.status_id = s.id\n"
				+ "WHERE t.user_id = ?";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			
			statement.setInt(1, userEntity.getId());
			
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				TaskEntity taskEntity = new TaskEntity();
				taskEntity.setId(resultSet.getInt("task_id"));
				taskEntity.setTaskName(resultSet.getString("task_name"));
				taskEntity.setStartDate(resultSet.getString("start_date"));
				taskEntity.setEndDate(resultSet.getString("end_date"));
				
				JobEntity jobEntity = new JobEntity();
				jobEntity.setId(resultSet.getInt("job_id"));
				jobEntity.setName(resultSet.getString("job_name"));
				
				taskEntity.setJob(jobEntity);
				
				userEntity = new UserEntity();
				userEntity.setId(resultSet.getInt("user_id"));
				userEntity.setFullname(resultSet.getString("fullname"));
				
				taskEntity.setUser(userEntity);
				
				StatusEntity statusEntity = new StatusEntity();
				statusEntity.setId(resultSet.getInt("status_id"));
				statusEntity.setName(resultSet.getString("status_name"));
				
				taskEntity.setStatus(statusEntity);
				
				listTask.add(taskEntity); 
			}
			
		} catch (Exception e) {
			System.out.println("Error findByUserId " + e.getMessage());
		}
		
		return listTask;
	}
	
	public List<TaskEntity> findByJobId(JobEntity jobEntity) {
		List<TaskEntity> listTask = new ArrayList<TaskEntity>();
		
		String query = "SELECT t.name AS task_name, \n"
				+ "t.start_date AS start_date, \n"
				+ "t.end_date AS end_date, \n"
				+ "s.id AS status_id, \n"
				+ "j.id AS job_id, \n"
				+ "u.id AS user_id \n"
				+ "FROM tasks t \n"
				+ "JOIN users u ON t.user_id = u.id\n"
				+ "JOIN jobs j ON t.job_id = j.id\n"
				+ "JOIN status s ON t.status_id = s.id\n"
				+ "WHERE t.job_id = ?";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			
			statement.setInt(1, jobEntity.getId());
			
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				TaskEntity taskEntity = new TaskEntity();
				taskEntity.setTaskName(resultSet.getString("task_name"));
				taskEntity.setStartDate(resultSet.getString("start_date"));
				taskEntity.setEndDate(resultSet.getString("end_date"));
				
				StatusEntity statusEntity = new StatusEntity();
				statusEntity.setId(resultSet.getInt("status_id"));
				
				taskEntity.setStatus(statusEntity);
				
				UserEntity userEntity = new UserEntity();
				userEntity.setId(resultSet.getInt("user_id"));
				
				taskEntity.setUser(userEntity);
				
				listTask.add(taskEntity);
			}
			
		} catch (Exception e) {
			System.out.println("Error findByJobId " + e.getMessage());
		}
		
		return listTask;
	}
	
	public List<StatusEntity> findAllStatus() {
		List<StatusEntity> listStatus = new ArrayList<StatusEntity>();
		
		String query = "SELECT *\n"
				+ "FROM status";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			ResultSet resultSet = statement.executeQuery();
			
			while(resultSet.next()) {
				StatusEntity statusEntity = new StatusEntity();
				statusEntity.setId(resultSet.getInt("id"));
				statusEntity.setName(resultSet.getString("name"));
				
				listStatus.add(statusEntity);
			}
			
		} catch (Exception e) {
			System.out.println("Error findAllStatus " + e.getMessage());
		}
		
		return listStatus;
	}
	
	public int addTask(TaskEntity taskEntity) {
		int count = 0;
		
		String query = "INSERT INTO tasks (name, start_date, end_date, user_id, job_id, status_id)\n"
				+ "VALUES (?, ?, ?, ?, ?, ?)";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			
			statement.setString(1, taskEntity.getTaskName());
			statement.setString(2, taskEntity.getStartDate());
			statement.setString(3, taskEntity.getEndDate());
			statement.setInt(4, taskEntity.getUser().getId());
			statement.setInt(5, taskEntity.getJob().getId());
			statement.setInt(6, taskEntity.getStatus().getId());
			
			count = statement.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error findAllTask" + e.getMessage());
		}
		
		return count;
	}
	
	public int deleteById(TaskEntity taskEntity) {
		int count = 0;
		
		String query = "DELETE FROM tasks WHERE id = ?";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			
			statement.setInt(1, taskEntity.getId());
			
			count = statement.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error deleteById " + e.getMessage());
		}
		
		return count;
	}
	
	public int updateById(TaskEntity taskEntity) {
		int count = 0;
		
		String query = "UPDATE tasks\n"
				+ "SET name = ?, start_date = ?, end_date = ?, user_id = ?, job_id = ?, status_id = ?\n"
				+ "WHERE id = ?";
		
		Connection connection = MysqlConfig.getConnection();
		
		try {
			PreparedStatement statement = connection.prepareStatement(query);
			
			statement.setString(1, taskEntity.getTaskName());
			statement.setString(2, taskEntity.getStartDate());
			statement.setString(3, taskEntity.getEndDate());
			statement.setInt(4, taskEntity.getUser().getId());
			statement.setInt(5, taskEntity.getJob().getId());
			statement.setInt(6, taskEntity.getStatus().getId());
			statement.setInt(7, taskEntity.getId());
			
			count = statement.executeUpdate();
		} catch (Exception e) {
			System.out.println("Error updateById " + e.getMessage());
		}
		
		return count;
	}
}
