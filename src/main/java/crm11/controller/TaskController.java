package crm11.controller;

import java.io.IOException;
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

@WebServlet(name = "taskController", urlPatterns = {"/task", "/task-add"})
public class TaskController extends HttpServlet {
	private TaskServices taskServices = new TaskServices();
	private JobServices jobServices = new JobServices();
	private UserServices userServices = new UserServices();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		String action = req.getParameter("action");
		
		switch (url) {
		case "/task":
			if("delete".equals(action)) {
				taskDelete(req, resp);
			} else if("update".equals(action)) {
				taskUpdateUi(req, resp);
			} else {
				taskUi(req, resp);
			}
			
			break;

		case "/task-add":
			taskAddUi(req, resp);
			break;
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		
		switch (url) {
		case "/task":
			taskUpdatePost(req, resp);
			break;

		case "/task-add":
			addTaskPost(req, resp);
			break;
		}
	}
	
	public void taskUi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity userEntity = userServices.getUsersById(Integer.parseInt(getUserIdUtil.getUserIdCookie(req, resp)));
		List<TaskEntity> listTaskEntities = taskServices.getAllTask();
		
		req.setAttribute("listTask", listTaskEntities);
		req.setAttribute("user", userEntity);
		
		req.getRequestDispatcher("task.jsp").forward(req, resp);
	}
	
	public void taskAddUi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity userEntity = userServices.getUsersById(Integer.parseInt(getUserIdUtil.getUserIdCookie(req, resp)));
		List<JobEntity> listJobEntities = jobServices.getAllJob();
		List<UserEntity> listUserEntities = userServices.getAllUsers();
		List<StatusEntity> listStatusEntities = taskServices.getAllStatus();
		
		req.setAttribute("listJob", listJobEntities);
		req.setAttribute("listUser", listUserEntities);
		req.setAttribute("listStatus", listStatusEntities);
		req.setAttribute("user", userEntity);
		
		req.getRequestDispatcher("task-add.jsp").forward(req, resp);
	}
	
	public void addTaskPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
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
		
		String message = taskServices.insertTask(taskEntity);
		
		req.setAttribute("message", message);
		
		req.getRequestDispatcher("task-add.jsp").forward(req, resp);
	}
	
	private void taskUpdatePost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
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
		
		resp.sendRedirect("task");
	}
	
	public void taskDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		TaskEntity taskEntity = new TaskEntity();
		taskEntity.setId(Integer.parseInt(req.getParameter("id")));
		
		String message = taskServices.deleteById(taskEntity);
		
		req.setAttribute("message", message);
		
		resp.sendRedirect("task");
	}
	
	private void taskUpdateUi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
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
		
		req.getRequestDispatcher("task-edit.jsp").forward(req, resp);
	}
}
