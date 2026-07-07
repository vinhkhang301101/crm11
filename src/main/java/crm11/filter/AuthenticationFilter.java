package crm11.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebFilter(filterName = "authenticationFilter", urlPatterns = {"/*"})
public class AuthenticationFilter implements Filter {
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse resp = (HttpServletResponse) response;
		
		String url = req.getServletPath();
		
		if(url.equals("/p-login")) {
			chain.doFilter(request, response);
			return;
		}
			
		String role = "";
		
		Cookie[] cookies = req.getCookies();
		
		if(cookies != null) {
			for (Cookie cookie : cookies) {
				if(cookie.getName().equals("role")) {
					role = cookie.getValue();
					break;
				}
			}
		}
		
		if(role.isEmpty()) {
			resp.sendRedirect(req.getContextPath() + "/p-login");
			return;
		}
		
		boolean isAuthorized = true;
		
		if(url.startsWith("/role")) {
			if(!role.equals("ROLE_ADMIN")) {
				isAuthorized = false;
			} 
		} else if(url.startsWith("/user") || url.startsWith("/job")) {
			if(!role.equals("ROLE_ADMIN") && !role.equals("ROLE_MANAGER")) {
				isAuthorized = false;
			}
		}
		
		if(isAuthorized == true) {
			chain.doFilter(request, response);
		} else {
			resp.sendRedirect(req.getContextPath());
		}
	}
}
