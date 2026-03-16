package com.example.demo.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.example.demo.DTO.Member;

@Mapper
public class MemberMapper {

	void insertMember(Member member);
	
	Member login(Member member);
}
