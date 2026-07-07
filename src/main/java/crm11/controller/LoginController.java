package crm11.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import crm11.entity.UserEntity;
import crm11.services.LoginServices;
import crm11.utils.HashUtil;

@WebServlet(name = "loginController", urlPatterns = {"/p-login"})
public class LoginController extends HttpServlet {
	private LoginServices loginServices = new LoginServices();
	String email = "";
	String password = "";
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Cookie[] cookies = req.getCookies();
		if(cookies != null && cookies.length > 0) {
			for (Cookie cookie : cookies) {
				String nameCookie = cookie.getName();
				String valueCookie = cookie.getValue();
				
				if(nameCookie.equals("email")) {
					email = valueCookie;
				}
				
				if(nameCookie.equals("password")) {
					password = valueCookie;
				}
			}
		}
		
		req.setAttribute("email", email);
		req.setAttribute("password", password);
		
		req.getRequestDispatcher("login.jsp").forward(req, resp);
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email = req.getParameter("email");
		String password = HashUtil.hash(req.getParameter("password"));
		String remember = req.getParameter("remember-me");
		
		System.out.println("Kiem tra remember " + remember);

		UserEntity userEntity = loginServices.checkLogin(email, password);
		
		if(userEntity != null && userEntity.getRole() != null) {
			Cookie cRole = new Cookie("role", userEntity.getRole().getName());
			cRole.setPath("/");
			cRole.setMaxAge(24 * 60 * 60);
			resp.addCookie(cRole);
			
			Cookie cId = new Cookie("id", String.valueOf(userEntity.getId()));
			cId.setPath("/");
			cId.setMaxAge(24 * 60 * 60);
			resp.addCookie(cId);
			
			if(remember != null) {
				Cookie cEmail = new Cookie("email", email);
				Cookie cPassword = new Cookie("password", password);
				
				//Cookie:
				//- Luôn đc truyền lên thông qua header
				//- Lưu trên máy người dùng
				//- 
				
				resp.addCookie(cEmail);
				resp.addCookie(cPassword);
			}
			
			resp.sendRedirect(req.getContextPath());
		} else {
			req.setAttribute("result", "Đăng nhập thất bại!");
			req.getRequestDispatcher("login.jsp").forward(req, resp);
		}
		
	}
}
