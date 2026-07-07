package crm11.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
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

@WebServlet(name = "profileController", urlPatterns = "/profile")
public class ProfileController extends HttpServlet {
	private UserServices userServices = new UserServices();
	private TaskServices taskServices = new TaskServices();	
	private JobServices jobServices = new JobServices();	
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String action = req.getParameter("action");
		
		if("update".equals(action)) {
			profileUpdateUi(req, resp);
		} else {
			userProfileUi(req, resp);
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		profileUpdatePost(req, resp);
	}
	
	public void userProfileUi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity userEntity = userServices.getUsersById(Integer.parseInt(getUserIdUtil.getUserIdCookie(req, resp)));
		List<TaskEntity> listTask = taskServices.getTaskByUserId(userEntity);
		
		double[] taskPercentage = taskServices.taskProgess(listTask);
		req.setAttribute("notStart", Math.round(taskPercentage[0]));
		req.setAttribute("inProgress", Math.round(taskPercentage[1]));
		req.setAttribute("complete", Math.round(taskPercentage[2]));
		
		req.setAttribute("listTask", listTask);
		req.setAttribute("user", userEntity);
		
		req.getRequestDispatcher("profile.jsp").forward(req, resp);
	}
	
	private void profileUpdateUi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity userEntity = userServices.getUsersById(Integer.parseInt(getUserIdUtil.getUserIdCookie(req, resp)));
		TaskEntity taskEntity = taskServices.getTaskByTaskId(Integer.parseInt(req.getParameter("id")));
		List<JobEntity> listJobEntities = jobServices.getAllJob();
		List<UserEntity> listUserEntities = userServices.getAllUsers();
		List<StatusEntity> listStatusEntities = taskServices.getAllStatus();
		
		req.setAttribute("listJob", listJobEntities);
		req.setAttribute("listUser", listUserEntities);
		req.setAttribute("listStatus", listStatusEntities);
		req.setAttribute("task", taskEntity);
		req.setAttribute("user", userEntity);
		
		req.getRequestDispatcher("profile-edit.jsp").forward(req, resp);
	}
	
	private void profileUpdatePost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
	    resp.setCharacterEncoding("UTF-8");
	    resp.setContentType("text/html; charset=UTF-8");
		
		TaskEntity taskEntity = new TaskEntity();
		taskEntity.setTaskName(req.getParameter("name"));
		taskEntity.setStartDate(req.getParameter("start_date"));
		taskEntity.setEndDate(req.getParameter("end_date"));
		
		JobEntity jobEntity = new JobEntity();
		jobEntity.setId(Integer.parseInt(req.getParameter("job")));
		
		taskEntity.setJob(jobEntity);
		
		UserEntity userEntity = new UserEntity();
		userEntity.setId(Integer.parseInt(req.getParameter("user")));
		
		taskEntity.setUser(userEntity);
		
		StatusEntity statusEntity = new StatusEntity();
		statusEntity.setId(Integer.parseInt(req.getParameter("status")));
		
		taskEntity.setStatus(statusEntity);
		
		taskEntity.setId(Integer.parseInt(req.getParameter("id")));
		
		String message = taskServices.updateById(taskEntity);
		
		req.setAttribute("message", message);
		
		resp.sendRedirect("profile");
	}
}
