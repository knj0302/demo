package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.mapper.MemberMapper;

@Service
public class MemberService {

	private final MemberMapper memberMapper;
	
	public MemberService(MemberMapper memberMapper) {
		this.memberMapper = memberMapper;
	}
	
	
	public void join(MemberMapper member) {
		memberMapper.insertMember(member);
	}
	
	public Member login(Member member) {
		return memberMapper.login(member);
	}
}
