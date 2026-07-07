package crm11.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm11.entity.RoleEntity;
import crm11.entity.StatusEntity;
import crm11.entity.TaskEntity;
import crm11.entity.UserEntity;
import crm11.services.TaskServices;
import crm11.services.UserServices;
import crm11.utils.HashUtil;
import crm11.utils.getUserIdUtil;

@WebServlet(name = "userController", urlPatterns = {"/user", "/user-add"})
public class UserController extends HttpServlet {
	private UserServices userServices = new UserServices();
	private TaskServices taskServices = new TaskServices();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		String action = req.getParameter("action");
		
		switch (url) {
		case "/user":
			if("delete".equals(action)) {
				userDelete(req, resp);
			} else if("update".equals(action)) {
				userUpdateUi(req, resp);
			} else if("see-details".equals(action)) {
				userDetailsUi(req, resp);
			} else {
				userUi(req, resp);
			}
			
			break;
			
		case "/user-add":
			userAddUi(req, resp);
			break;
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		
		switch (url) {
		case "/user":
			userUpdatePost(req, resp);
			break;
			
		case "/user-add":
			userAddPost(req, resp);
			break;
			
		/**
		 * MD5 -> SHA1 -> SHA256 -> SHA512 -> Bcrypt -> HMAC -> RSA -> Hybrid
		 * Chuẩn mã hóa MD5:
		 * - Mã hóa 1 chiều
		 * - Mã hóa 2 chiều
		 * 
		 */
		
		}
	}
	
	private void userAddPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
	    resp.setCharacterEncoding("UTF-8");
	    resp.setContentType("text/html; charset=UTF-8");
		
		UserEntity userEntity = new UserEntity();
		userEntity.setFullname(req.getParameter("fullname"));
		userEntity.setEmail(req.getParameter("email"));
		userEntity.setPassword(HashUtil.hash(req.getParameter("password")));
		userEntity.setPhone(req.getParameter("phone"));
		
		RoleEntity roleEntity = new RoleEntity();
		roleEntity.setId(Integer.parseInt(req.getParameter("role")));
		
		userEntity.setRole(roleEntity);
		
		String message = userServices.insertUser(userEntity);
		
		req.setAttribute("message", message);
		
		resp.sendRedirect("user");
	}
	
	private void userUpdatePost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
	    resp.setCharacterEncoding("UTF-8");
	    resp.setContentType("text/html; charset=UTF-8");
		
		UserEntity userEntity = new UserEntity();
		userEntity.setFullname(req.getParameter("fullname"));
		userEntity.setEmail(req.getParameter("email"));
		userEntity.setPhone(req.getParameter("phone"));
		
		RoleEntity roleEntity = new RoleEntity();
		roleEntity.setId(Integer.parseInt(req.getParameter("role")));
		
		userEntity.setRole(roleEntity);
		
		userEntity.setId(Integer.parseInt(req.getParameter("id")));
		
		String message = userServices.updateUserById(userEntity);
		
		req.setAttribute("message", message);
		
		resp.sendRedirect("user");
	}
	
	private void userDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity userEntity = new UserEntity();
		userEntity.setId(Integer.parseInt(req.getParameter("id")));
		
		String message = userServices.deleteUserById(userEntity);
		
		req.setAttribute("message", message);
		
		resp.sendRedirect("user");
	}
	
	private void userUi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity userEntity = userServices.getUsersById(Integer.parseInt(getUserIdUtil.getUserIdCookie(req, resp)));
		List<UserEntity> listUserEntities = userServices.getAllUsers();
		
		req.setAttribute("listUser", listUserEntities);
		req.setAttribute("user", userEntity);
		
		req.getRequestDispatcher("user-table.jsp").forward(req, resp);
	}
	
	private void userAddUi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity userEntity = userServices.getUsersById(Integer.parseInt(getUserIdUtil.getUserIdCookie(req, resp)));
		List<RoleEntity> listRoleEntities = userServices.getAllRole();
		
		req.setAttribute("listRole", listRoleEntities);
		req.setAttribute("user", userEntity);
		
		req.getRequestDispatcher("user-add.jsp").forward(req, resp);
	}
	
	private void userUpdateUi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity profile = userServices.getUsersById(Integer.parseInt(getUserIdUtil.getUserIdCookie(req, resp)));
		UserEntity userEntity = userServices.getUsersById(Integer.parseInt(req.getParameter("id")));
		List<RoleEntity> listRoleEntities = userServices.getAllRole();
		
		req.setAttribute("listRole", listRoleEntities);
		req.setAttribute("user", userEntity);
		req.setAttribute("profile", profile);
		
		req.getRequestDispatcher("user-update.jsp").forward(req, resp);
	}
	
	private void userDetailsUi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity userEntity = userServices.getUsersById(Integer.parseInt(req.getParameter("id")));
		List<TaskEntity> listTask = taskServices.getTaskByUserId(userEntity);
		List<StatusEntity> listStatus = taskServices.getAllStatus();
		
		double[] taskPercentage = taskServices.taskProgess(listTask);
		req.setAttribute("notStart", Math.round(taskPercentage[0]));
		req.setAttribute("inProgress", Math.round(taskPercentage[1]));
		req.setAttribute("complete", Math.round(taskPercentage[2]));
		
		req.setAttribute("listTask", listTask);
		req.setAttribute("listStatus", listStatus);
		req.setAttribute("user", userEntity);
		
		req.getRequestDispatcher("user-details.jsp").forward(req, resp);
	}
}
