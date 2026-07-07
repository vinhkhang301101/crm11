package crm11.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm11.entity.JobEntity;
import crm11.entity.StatusEntity;
import crm11.entity.TaskEntity;
import crm11.entity.UserEntity;
import crm11.services.JobServices;
import crm11.services.TaskServices;
import crm11.services.UserServices;
import crm11.utils.getUserIdUtil;

@WebServlet(name = "jobController", urlPatterns = {"/job", "/job-add"})
public class JobController extends HttpServlet {
	private JobServices jobServices = new JobServices();
	private TaskServices taskServices = new TaskServices();
	private UserServices userServices = new UserServices();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		String action = req.getParameter("action");
		
		switch (url) {
		case "/job":
			if("delete".equals(action)) {
				jobDelete(req, resp);
			} else if("update".equals(action)) {
				jobUpdateUi(req, resp);
			} else if("see-details".equals(action)) {
				jobDetailsUi(req, resp);
			} else {
				jobUi(req, resp);
			}
			
			break;

		case "/job-add":
			jobAddUi(req, resp);
			break;
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		
		switch (url) {
		case "/job":
			jobUpdatePost(req, resp);
			break;

		case "/job-add":
			jobAddPost(req, resp);
			break;
		}
	}
	
	public void jobUi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity userEntity = userServices.getUsersById(Integer.parseInt(getUserIdUtil.getUserIdCookie(req, resp)));
		List<JobEntity> listJobEntities = jobServices.getAllJob();
		
		req.setAttribute("listJob", listJobEntities);
		req.setAttribute("user", userEntity);
		
		req.getRequestDispatcher("job.jsp").forward(req, resp);
	}
	
	public void jobAddUi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity userEntity = userServices.getUsersById(Integer.parseInt(getUserIdUtil.getUserIdCookie(req, resp)));
		
		req.setAttribute("user", userEntity);
		
		req.getRequestDispatcher("job-add.jsp").forward(req, resp);
	}
	
	public void jobAddPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
	    resp.setCharacterEncoding("UTF-8");
	    resp.setContentType("text/html; charset=UTF-8");
		
		JobEntity jobEntity = new JobEntity();
		jobEntity.setName(req.getParameter("name"));
		jobEntity.setStartDate(req.getParameter("start_date"));
		jobEntity.setEndDate(req.getParameter("end_date"));
		
		String message = jobServices.insertJob(jobEntity);
		
		req.setAttribute("message", message);
		
		resp.sendRedirect("job");
	}
	
	private void jobUpdatePost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
	    resp.setCharacterEncoding("UTF-8");
	    resp.setContentType("text/html; charset=UTF-8");
		
		JobEntity jobEntity = new JobEntity();
		jobEntity.setName(req.getParameter("name"));
		jobEntity.setStartDate(req.getParameter("start_date"));
		jobEntity.setEndDate(req.getParameter("end_date"));
		jobEntity.setId(Integer.parseInt(req.getParameter("id")));
		
		String message = jobServices.updateById(jobEntity);
		
		req.setAttribute("message", message);

		resp.sendRedirect("job");
	}
	
	public void jobDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		JobEntity jobEntity = new JobEntity();
		jobEntity.setId(Integer.parseInt(req.getParameter("id")));
		
		String message = jobServices.deleteById(jobEntity);
		
		req.setAttribute("message", message);
		
		resp.sendRedirect("job");
	}
	
	private void jobUpdateUi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity userEntity = userServices.getUsersById(Integer.parseInt(getUserIdUtil.getUserIdCookie(req, resp)));
		JobEntity jobEntity = jobServices.getJobById(Integer.parseInt(req.getParameter("id")));
		List<JobEntity> listJobEntities = jobServices.getAllJob();
		
		req.setAttribute("listJob", listJobEntities);
		req.setAttribute("job", jobEntity);
		req.setAttribute("user", userEntity);
		
		req.getRequestDispatcher("job-edit.jsp").forward(req, resp);
	}
	
	private void jobDetailsUi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity userEntity = userServices.getUsersById(Integer.parseInt(getUserIdUtil.getUserIdCookie(req, resp)));
		JobEntity jobEntity = jobServices.getJobById(Integer.parseInt(req.getParameter("id")));
		List<TaskEntity> listTask = taskServices.getTaskByJobId(jobEntity);
		List<StatusEntity> listStatus = taskServices.getAllStatus();
		List<UserEntity> listUser = userServices.getAllUsers();
		
		double[] taskPercentage = taskServices.taskProgess(listTask);
		req.setAttribute("notStart", Math.round(taskPercentage[0]));
		req.setAttribute("inProgress", Math.round(taskPercentage[1]));
		req.setAttribute("complete", Math.round(taskPercentage[2]));
		
		req.setAttribute("listTask", listTask);
		req.setAttribute("listStatus", listStatus);
		req.setAttribute("listUser", listUser);
		req.setAttribute("job", jobEntity);
		req.setAttribute("user", userEntity);
		
		req.getRequestDispatcher("job-details.jsp").forward(req, resp);
	}
}
