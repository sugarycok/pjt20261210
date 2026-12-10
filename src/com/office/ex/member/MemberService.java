package com.office.ex.member;

public class MemberService {

	// 비지니스 업무

	public int signup(MemberDto memberDto, MemberDao memberDao) {

		int result = memberDao.insertNewMember(memberDto); // 심화: 같은 아이디가 이미 있는가 확인기능

		return result;
	}

	public int signIn(MemberDto memberDto2, MemberDao memberDao) {

		int result = memberDao.searchMemberMyMemIdAndMemPw(memberDto2);

		return result;
	}

	public int modifyMember(MemberDto memberDto3, MemberDto modifyDto, MemberDao memberDao) {

		int result = memberDao.updateMember(memberDto3, modifyDto);

		return result;
	}

	public int withdrawMember(MemberDto memberDto4, MemberDao memberDao) {
		
		int result = memberDao.deleteMember(memberDto4, memberDao);
		return result;
	}

}
