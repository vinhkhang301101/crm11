package crm11.services;

import java.util.List;

import crm11.entity.JobEntity;
import crm11.repository.JobRepository;

public class JobServices {
	private JobRepository jobRepository = new JobRepository();
	
	public List<JobEntity> getAllJob() {
		return jobRepository.findAll();
	}
	
	public JobEntity getJobById(int id) {
		return jobRepository.findById(id);
	}
	
	public String insertJob(JobEntity jobEntity) {
		String message = "Failed!";
		
		int count = jobRepository.addJob(jobEntity);
		
		if (count > 0) {
			message = "Success!";
		}
		
		return message;
	}
	
	public String deleteById(JobEntity jobEntity) {
		String message = "Failed!";
		
		int count = jobRepository.deleteById(jobEntity);
		if(count > 0) {
			message = "Success!";
		}
		
		return message;
	}
	
	public String updateById(JobEntity jobEntity) {
		String message = "Failed!";
		
		int count = jobRepository.updateById(jobEntity);
		if(count > 0) {
			message = "Success!";
		}
		
		return message;
	}
}
