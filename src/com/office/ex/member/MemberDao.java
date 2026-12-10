package com.office.ex.member;

import java.util.ArrayList;
import java.util.List;

public class MemberDao {

	// DB 통신 업무

	List<MemberDto> members = new ArrayList<MemberDto>();

	public int insertNewMember(MemberDto memberDto) {

		// 심화: 중복 아이디 검사
		for (int i = 0; i < members.size(); i++) {

			if (members.get(i).getMemId().equals(memberDto.getMemId())) {

				return 0; // 중복 아이디 존재

			}
		}

		members.add(memberDto);

		return 1; // 회원가입 성공
	}

	public int searchMemberMyMemIdAndMemPw(MemberDto memberDto2) {

		for (int i = 0; i < members.size(); i++) {
			if (members.get(i).getMemId().equals(memberDto2.getMemId())
					&& members.get(i).getMemPw().equals(memberDto2.getMemPw())) {
				return 1; // 성공
			}
		}

		return 0;
	}

	// 회원 정보 수정
	public int updateMember(MemberDto memberDto3, MemberDto modifyDto) {

		for (int i = 0; i < members.size(); i++) {

			if (members.get(i).getMemId().equals(memberDto3.getMemId())
					&& members.get(i).getMemPw().equals(memberDto3.getMemPw())) {

				members.get(i).setMemPw(modifyDto.getMemPw());
				members.get(i).setMemMail(modifyDto.getMemMail());
				members.get(i).setMemPhone(modifyDto.getMemPhone());

				return 1; // 성공
			}
		}

		return 0; // 실패
	}

	// 회원 탈퇴

	public int deleteMember(MemberDto memberDto4, MemberDao memberDao) {
		for (int i = 0; i < members.size(); i++) {

			if (members.get(i).getMemId().equals(memberDto4.getMemId())
					&& members.get(i).getMemPw().equals(memberDto4.getMemPw())) {

				members.remove(i);

				return 1; // 탈퇴 성공
			}
		}

		return 0; // 탈퇴 실패

	}

}
