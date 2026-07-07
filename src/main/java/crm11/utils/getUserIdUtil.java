package crm11.utils;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class getUserIdUtil extends HttpServlet {
	public static String getUserIdCookie(HttpServletRequest req, HttpServletResponse resp) {
		String id = "";
		
		Cookie[] cookies = req.getCookies();
		
		if(cookies != null) {
			for (Cookie cookie : cookies) {
				String name = cookie.getName();
				String value = cookie.getValue();
				
				if(name.equals("id")) {
					id = value;
				}
			}
		}
		
		return id;
	}
}
