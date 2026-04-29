package com.example.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.example.demo.interceptor.LoginInterceptor;

@Configuration
public class WebConfig implements WebMvcConfigurer {

	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		// registry.addInterceptor( new LoginInterceptor() ).addPathPatterns("/list",
		// "/main");
		registry.addInterceptor(new LoginInterceptor()) // interceptor패키지의 LoginInterceptor 실행(로그인여부확인)
				.addPathPatterns("/api/**") // 로그인체크 url:port/api/로 시작하는 모든 url
				.excludePathPatterns("/api/member/login", "/api/member/join", // 다만 excludePathPatterns에 추가된 url은 제외.
						"/api/hello/welcome", "/api/hello/bye");
	}

	@Override
	public void addCorsMappings(CorsRegistry resgistry) {
		resgistry.addMapping("/**")
			.allowedOrigins("http://localhost:5173")
			.allowedMethods("*")
			.allowCredentials(true);	
	}

	// public void addCor

}
