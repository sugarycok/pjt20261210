package com.office.ex.member;

import java.util.Scanner;

public class MemberController {

	// 사용자 요청 분석
	public void execute() {

		Scanner scanner = new Scanner(System.in);
		boolean systemFlag = true;

		String memId = null;
		String memPw = null;
		String memMail = null;
		String memPhone = null;

		MemberService memberService = new MemberService();
		MemberDao memberDao = new MemberDao();

		while (systemFlag) {
			System.out.println("1. sign-up   2. sign-in    3. modify    4.withdraw    99.shutdown");
			int selectedMenuNumber = scanner.nextInt();

			switch (selectedMenuNumber) {
			case 1: // 회원가입

				System.out.println("Input new mamber ID!!");
				memId = scanner.next();

				// 심화: 비밀번호 길이 제한(4~12자)
				while (true) {

					System.out.println("Input new mamber PW!!");
					memPw = scanner.next();

					if (memPw.length() >= 4 && memPw.length() <= 12) {
						break;
					} else {
						System.out.println("PW must be 4~12 characters!!");
					}

				}

				System.out.println("Input new mamber MAIL!!");
				memMail = scanner.next();

				System.out.println("Input new mamber PHONE!!");
				memPhone = scanner.next();

				MemberDto memberDto = new MemberDto(memId, memPw, memMail, memPhone);

				int resultForSignUp = memberService.signup(memberDto, memberDao);

				if (resultForSignUp > 0) {

					System.out.println("SIGNUP SUCCESS!!");

				} else {

					System.out.println("SIGNUP FAIL!!");
					System.out.println("ID already exists!!");

				}

				break;

			case 2: // 로그인

				System.out.println("Input mamber ID!!");
				memId = scanner.next();

				System.out.println("Input mamber PW!!");
				memPw = scanner.next();

				MemberDto memberDto2 = new MemberDto(memId, memPw, null, null);
				int resultForSignIn = memberService.signIn(memberDto2, memberDao);

				if (resultForSignIn > 0) { // MMI: 컨트롤러 <--> 서비스
					System.out.println("SignIn SUCCESS!!");
				} else {
					System.out.println("SignIn FAIL!!");
				}

				break;

			case 3: // 정보수정
				System.out.println("Input mamber ID!!");
				memId = scanner.next();

				System.out.println("Input mamber PW!!");
				memPw = scanner.next();

				MemberDto memberDto3 = new MemberDto(memId, memPw, null, null);
				int resultForCheck = memberService.signIn(memberDto3, memberDao);

				if (resultForCheck > 0) {
					System.out.println("Check SUCCESS!!");

					// 새로운 정보 입력
					// 심화: 비밀번호 길이 제한
					while (true) {

						System.out.println("Input new mamber PW!!");
						memPw = scanner.next();

						if (memPw.length() >= 4 && memPw.length() <= 12) {
							break;
						} else {
							System.out.println("PW must be 4~12 characters!!");
						}

					}

					System.out.println("Input new mamber MAIL!!");
					memMail = scanner.next();

					System.out.println("Input new mamber PHONE!!");
					memPhone = scanner.next();

					MemberDto modifyDto = new MemberDto(memId, memPw, memMail, memPhone);
					int resultForModify = memberService.modifyMember(memberDto3, modifyDto, memberDao);

					if (resultForModify > 0) { // MMI: 컨트롤러 <--> 서비스
						System.out.println("modify SUCCESS!!");
					} else {
						System.out.println("modify FAIL!!");
					}

				} else {
					System.out.println("Check FAIL!!");
				}

				break;

			case 4: // 탈퇴
				System.out.println("Input mamber ID!!");
				memId = scanner.next();

				System.out.println("Input mamber PW!!");
				memPw = scanner.next();

				MemberDto memberDto4 = new MemberDto(memId, memPw, null, null);
				int resultForWithdrawCheck = memberService.signIn(memberDto4, memberDao);

				if (resultForWithdrawCheck > 0) {
					System.out.println("Member Check SUCCESS!!");

					// 회원 탈퇴 요청
					int resultForWithdraw = memberService.withdrawMember(memberDto4, memberDao);

					if (resultForWithdraw > 0) {
						System.out.println("WITHDRAW SUCCESS!!");
					} else {
						System.out.println("WITHDRAW FAIL!!");
					}

				} else {
					System.out.println("Member Check FAIL!!");
				}

				break;

			case 99: // 종료

				System.out.println("SHUTDOWN!!");
				systemFlag = false;

				break;
			}

		}

		scanner.close();

	}

}
