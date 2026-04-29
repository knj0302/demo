package com.example.demo.interceptor;

import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginInterceptor implements HandlerInterceptor{

	@Override
	public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) throws Exception {
		
		HttpSession session = req.getSession();
		
		Object user_info = session.getAttribute("loginSession");
		
		
		System.out.println("Call LoginInterceptor!!!!!");
		if( user_info == null ) {//세션에 로그인정보가 없는경우 체크.
			
			System.out.println("no session!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
			
	        res.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401
	        return false;
	        
			/*
			res.sendRedirect("/api/member/login");
			return false;
			*/
		}		

		return true;
	}
	
}
