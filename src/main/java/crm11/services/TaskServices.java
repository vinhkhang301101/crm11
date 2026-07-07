package crm11.services;

import java.util.List;

import crm11.entity.JobEntity;
import crm11.entity.StatusEntity;
import crm11.entity.TaskEntity;
import crm11.entity.UserEntity;
import crm11.repository.TaskRepository;

public class TaskServices {
	private TaskRepository taskRepository = new TaskRepository();
	
	public List<TaskEntity> getAllTask() {
		return taskRepository.findAllTask();
	}
	
	public TaskEntity getTaskByTaskId(int id) {
		return taskRepository.findByTaskId(id);
	}
	
	public List<TaskEntity> getTaskByUserId(UserEntity userEntity) {
		return taskRepository.findByUserId(userEntity);
	}
	
	public List<TaskEntity> getTaskByJobId(JobEntity jobEntity) {
		return taskRepository.findByJobId(jobEntity);
	}
	
	public List<StatusEntity> getAllStatus() {
		return taskRepository.findAllStatus();
	}
	
	public String insertTask(TaskEntity taskEntity) {
		String message = "Failed!";
		
		int count = taskRepository.addTask(taskEntity);
		
		if(count > 0) {
			message = "Success!";
		}
		
		return message;
	}
	
	public String deleteById(TaskEntity taskEntity) {
		String message = "Failed!";
		
		int count = taskRepository.deleteById(taskEntity);
		if(count > 0) {
			message = "Success!";
		}
		
		return message;
	}
	
	public String updateById(TaskEntity taskEntity) {
		String message = "Failed!";
		
		int count = taskRepository.updateById(taskEntity);
		if(count > 0) {
			message = "Success!";
		}
		
		return message;
	}
	
	public double[] taskProgess(List<TaskEntity> listTask) {
		double[] taskPercentage = {0, 0, 0};
		
		if(listTask == null || listTask.isEmpty()) {
			return taskPercentage;
		}
		
		int total = listTask.size();
		int countNotStart = 0;
		int countInProgress = 0;
		int countComplete = 0;
		
		for(TaskEntity taskEntity : listTask) {
			int statusId = taskEntity.getStatus().getId();
			if(statusId == 1) {
				countNotStart++;
			} else if(statusId == 2) {
				countInProgress++;
			} else if(statusId == 3) {
				countComplete++;
			}
		}
		
		taskPercentage[0] = (double) countNotStart / total * 100;
		taskPercentage[1] = (double) countInProgress / total * 100;
		taskPercentage[2] = (double) countComplete / total * 100;
		
		return taskPercentage;
	}
}
