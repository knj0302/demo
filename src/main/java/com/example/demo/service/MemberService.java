package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.example.demo.dto.Member;
import com.example.demo.mapper.MemberMapper;

@Service
public class MemberService {

	private final MemberMapper memberMapper;
	
	public MemberService(MemberMapper memberMapper) {
		this.memberMapper = memberMapper;  
	}
	
	
	public void join(Member member) {
		System.out.println("Call MemberService.join('member')!!!!!!!");
		memberMapper.insertMember(member);
	}
	
	
	public Member login(Member member) {
		System.out.println("Call MemberService.login('member')!!!!!!!");
		
		return memberMapper.selectMember(member);
	}
	
	
	public List<Member> list() {
		System.out.println("Call MemberService.list()!!!!!!!");

		//리턴데이터 : member객체 여러개=>list
		
		return memberMapper.selectList();//반환되는 값이 List<Member>
	
		//list : Member(id, pwd, name)-Member-Member-Member-Member-Member-Member
		//list : object-object-object-object-object-object-object
	}
	
}
