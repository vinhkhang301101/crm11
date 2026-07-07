package crm11.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm11.entity.RoleEntity;
import crm11.entity.UserEntity;
import crm11.services.RoleServices;
import crm11.services.UserServices;
import crm11.utils.getUserIdUtil;

@WebServlet(name = "roleController", urlPatterns = {"/role", "/role-add"})
public class RoleController extends HttpServlet {
	private UserServices userServices = new UserServices();
	private RoleServices roleServices = new RoleServices();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		String action = req.getParameter("action");
		
		switch (url) {
		case "/role":
			if("delete".equals(action)) {
				deleteRole(req, resp);
			} else if("update".equals(action)) {
				editRoleUi(req, resp);
			} else {
				roleUi(req, resp);
			}
			
			break;

		case "/role-add":
			roleAddUi(req, resp);
			break;
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getServletPath();
		
		switch (url) {
		case "/role":
			roleEditPost(req, resp);
			break;

		case "/role-add":
			roleAddPost(req, resp);
			break;
		}
	}
	
	public void roleAddPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
	    resp.setCharacterEncoding("UTF-8");
	    resp.setContentType("text/html; charset=UTF-8");
		
		RoleEntity roleEntity = new RoleEntity();
		roleEntity.setName(req.getParameter("name"));
		roleEntity.setDescription(req.getParameter("description"));
		
		String message = roleServices.insertRole(roleEntity);
		
		req.setAttribute("message", message);
		
		resp.sendRedirect("role");
	}
	
	public void roleEditPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
	    resp.setCharacterEncoding("UTF-8");
	    resp.setContentType("text/html; charset=UTF-8");
		
		RoleEntity roleEntity = new RoleEntity();
		roleEntity.setName(req.getParameter("name"));
		roleEntity.setDescription(req.getParameter("description"));
		roleEntity.setId(Integer.parseInt(req.getParameter("id")));
		
		String message = roleServices.updateRole(roleEntity);
		
		req.setAttribute("message", message);
		
		resp.sendRedirect("role");
	}
	
	public void roleUi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity userEntity = userServices.getUsersById(Integer.parseInt(getUserIdUtil.getUserIdCookie(req, resp)));
		List<RoleEntity> listRolesEntities = userServices.getAllRole();
		
		req.setAttribute("listRole", listRolesEntities);
		req.setAttribute("user", userEntity);
		
		req.getRequestDispatcher("role-table.jsp").forward(req, resp);
	}
	
	public void roleAddUi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity userEntity = userServices.getUsersById(Integer.parseInt(getUserIdUtil.getUserIdCookie(req, resp)));
		
		req.setAttribute("user", userEntity);
		
		req.getRequestDispatcher("role-add.jsp").forward(req, resp);
	}
	
	public void editRoleUi(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		UserEntity userEntity = userServices.getUsersById(Integer.parseInt(getUserIdUtil.getUserIdCookie(req, resp)));
		RoleEntity roleEntity = roleServices.getRoleById(Integer.parseInt(req.getParameter("id")));
		
		req.setAttribute("role", roleEntity);
		req.setAttribute("user", userEntity);
		
		req.getRequestDispatcher("role-edit.jsp").forward(req, resp);
	}
	
	public void deleteRole(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		RoleEntity roleEntity = new RoleEntity();
		roleEntity.setId(Integer.parseInt(req.getParameter("id")));
		
		String message = roleServices.deleteRole(roleEntity);
		
		req.setAttribute("message", message);
		
		resp.sendRedirect("role");
	}
}
