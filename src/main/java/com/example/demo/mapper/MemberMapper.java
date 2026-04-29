package com.example.demo.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import com.example.demo.dto.Member;

@Mapper
public interface MemberMapper {
	//회원가입
	void insertMember(Member member);
		
	//로그인
	Member selectMember(Member member);
	
	//회원목록조회
	List<Member> selectList();
	//(Member)-(Member)-(      )-(      )-(      )-(      )
}


