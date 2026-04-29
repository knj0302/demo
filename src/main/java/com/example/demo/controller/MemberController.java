package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Member;
import com.example.demo.service.MemberService;

import jakarta.servlet.http.HttpSession;

//@Controller
@RestController
@RequestMapping("/api/member")
public class MemberController {

	//MemberService선언이 누락..!!!
	
	
	private final MemberService memberService;

	public MemberController(MemberService memberService) {
		this.memberService = memberService;
		
	}
	
	
	//회원가입 화면을 요청.
	@GetMapping("/join")
	public String join(){
		return "member/join";
	}
	
	
	//회원가입 화면에서 입력한 사용자정보를 DB에 저장하도록 요청.
	@PostMapping("/join")
	public String join(Member member) {
		
		System.out.println(">>>>>>>>>>>>>Call join Logic!!!"+member);
		System.out.println(">>>>>>>>>>>>>getId() : "+member.getId() );

		memberService.join(member);
		System.out.println(">>>Success join Logic!!!");
		
		return "member/login";		
	}
	
	//로그인 화면을 요청.
	@GetMapping("/login")
	public String login(){
		return "member/login";
	}
	
	@PostMapping("/login")
	public Member login(@RequestBody Member member, HttpSession session) {
		
		System.out.println(">>>>>>>>>>>>>Call login Logic!!!");
		System.out.println(">>>>>>>>>>>>>getId() : "+member.getId() );
		System.out.println(">>>>>>>>>>>>>getPwd() : "+member.getPwd() );
		
		
		Member loginInfo = memberService.login(member);
		
		
		if( loginInfo != null ) {
			System.out.println("로그인성공!!!!! : "+loginInfo.getName());
			
			session.setAttribute("loginSession", loginInfo);//로그인세션 생성
			session.setMaxInactiveInterval(60*3);//세션 수명을 5초 동안 유지.
			
			
			return loginInfo;
		}	
		System.out.println("로그인실패!!!!!");
		
		return loginInfo;
	}
	
	
	
	@PostMapping("/login2")
	public String login2(Member member, Model model, HttpSession session) {
		
		System.out.println(">>>>>>>>>>>>>Call login Logic!!!"+member);
		System.out.println(">>>>>>>>>>>>>getId() : "+member.getId() );
		
		
		//로그인 로직
		Member loginInfo = memberService.login(member);
		
		
		//로그인세션관련 작업추가
		/*
		 * 1. 로그인세션생성 
		 * 2. 로그인세션 존재여부 -> 존재하면 컨트롤러에서 해당 요청작업 수행, 존재하지않는다면 로그인부터하도록(세션만들도록)
		 * 3. 암호화하여 db에 패스워드 정보 저장
		 * 4. 암호화된 패스워드를 사용하여 로그인로직
		 */
		
		
		/*
		 * 세션(session)관련 주요 메서드
		 * setAttribute : 세션정봄설정하기
		 * getAttribute : 세션정보가져오기
		 * invalidate : 세션삭제
		 * setMaxInactiveInterval : 세션의유효시간(괄호안에는 초단위 : ex 3분=60*3)
		 */
		
		
		if( loginInfo != null ) {
			//1. 로그인세션생성(2026.03.25)-----
			session.setAttribute("loginSession", loginInfo);
			session.setMaxInactiveInterval(60*3);//세션 수명을 5초 동안 유지.
			//---------------------------
			
			System.out.println("로그인성공!!!!! : "+loginInfo.getName());
			
			//model.addAttribute("name", loginInfo.getName() );
			model.addAttribute("info", session.getAttribute("loginSession") );
			return "/member/main";//로그인 성공
		}	
		System.out.println("로그인실패!!!!!");
		return "/member/login";//	로그인 실패
	}
	
	
	//로그아웃
	@GetMapping("/logout")
	public String logout(HttpSession session){
		System.out.println(">>>>>>>>>>>>>Call logout Logic!!!");

		session.invalidate();//세션삭제
		
		return "/member/login";//로그인화면 이동..
	}
	
	
	

	@PostMapping("/list")
	public List<Member> list() {
		
		System.out.println(">>>>>>>>>>>>>Call list Logic!!!");
		
		List<Member> members = memberService.list(); // 리턴타입 : List<Member>

		for(Member m : members ){
			m.setPwd(null);
		}
		
		return members;
	}
 
	
	
	

	@GetMapping("/list2")
	public String list2(Model model) {
		
		System.out.println(">>>>>>>>>>>>>Call list Logic!!!");
		
		List<Member> rt_mems = memberService.list(); // 리턴타입 : List<Member>
		//List<Member> rt_mems = null;
		System.out.println(">>>>>>>>>>>>>Success list Logic!!!");

		model.addAttribute("list", rt_mems);
		
		return "member/list";
	}
 
	
}
