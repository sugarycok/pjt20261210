package com.office.ex.member;

import java.util.Scanner;
import java.util.HashMap;

import com.office.ex.memo.MemoController;
import com.office.ex.memo.MemoService;
import com.office.ex.memo.MemoDao;

public class MemberController {

	// 사용자 요청 분석
	public void execute() {

		Scanner scanner = new Scanner(System.in);
		boolean systemFlag = true;

		String memId = null;
		String memPw = null;
		String memMail = null;
		String memPhone = null;
		
		// 로그인 정보 관리
		HashMap<String, String> loginMember = new HashMap<String, String>();

		MemberService memberService = new MemberService();
		MemberDao memberDao = new MemberDao();

		// 메모 서비스 관련 객체 생성
		MemoController memoController = new MemoController();
		MemoService memoService = new MemoService();
		MemoDao memoDao = new MemoDao();
		
		while (systemFlag) {
			
			if (loginMember.isEmpty()) {

			    // 로그아웃 상태
			    System.out.println("1. sign-up   2. sign-in   99. shutdown");

			} else {

			    // 로그인 상태
				System.out.println("LOGIN ID : " + loginMember.get("memId"));

				System.out.println("3. modify   4. withdraw   5. sign-out");
				System.out.println("6. write memo   7. read memo");
				System.out.println("8. modify memo   9. delete memo");
				System.out.println("99. shutdown");

			}
			
			int selectedMenuNumber = scanner.nextInt();

			// 로그아웃 상태
			if (loginMember.isEmpty()) {

			    if (selectedMenuNumber != 1
			            && selectedMenuNumber != 2
			            && selectedMenuNumber != 99) {

			        System.out.println("LOGIN REQUIRED!!");

			        continue;
			    }

			} else {

			    // 로그인 상태
			    if (selectedMenuNumber == 1
			            || selectedMenuNumber == 2) {

			        System.out.println("ALREADY SIGNED IN!!");

			        continue;
			    }
			}
			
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
					
					loginMember.put("memId", memId);
					
					System.out.println("SignIn SUCCESS!!");
					
				} else {
					
					System.out.println("SignIn FAIL!!");
					
				}

				break;

			case 3: // 정보수정
				
				memId = loginMember.get("memId");
				
			    System.out.println("LOGIN ID : " + memId);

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
				
				memId = loginMember.get("memId");

			    System.out.println("LOGIN ID : " + memId);

			    System.out.println("Input mamber PW!!");
			    memPw = scanner.next();

				MemberDto memberDto4 = new MemberDto(memId, memPw, null, null);
				int resultForWithdrawCheck = memberService.signIn(memberDto4, memberDao);

				if (resultForWithdrawCheck > 0) {
					System.out.println("Member Check SUCCESS!!");

					// 회원 탈퇴 요청
					int resultForWithdraw = memberService.withdrawMember(memberDto4, memberDao);

					if (resultForWithdraw > 0) {

					    loginMember.clear();

					    System.out.println("WITHDRAW SUCCESS!!");

					} else {

					    System.out.println("WITHDRAW FAIL!!");

					}
					
				} else {
					
					System.out.println("Member Check FAIL!!");
					
				}

				break;
				
			case 5: //로그아웃
				
				if(!loginMember.isEmpty()) {
					
					loginMember.clear();
					
					System.out.println("SignOut SUCCESS!!");
					
				}else {
					
					System.out.println("LOGIN REQUIRED!!");
					
				}
				
				break;
				
			case 6: // 메모 작성

			    memId = loginMember.get("memId");

			    // nextInt() 입력 후 남은 줄바꿈 제거
			    scanner.nextLine();

			    // 메모 작성 기능 호출
			    memoController.writeMemo(
			            scanner, memId, memoService, memoDao);

			    break;


			default: // 잘못된 메뉴 번호

			    System.out.println("INVALID MENU NUMBER!!");

			    break;				
			    
			case 7: // 나의 메모 조회

			    memId = loginMember.get("memId");

			    memoController.readMemo(memId, memoService, memoDao);

			    break;
			    
			case 8: // 나의 메모 수정

			    memId = loginMember.get("memId");

			    memoController.modifyMemo(
			            scanner, memId, memoService, memoDao);

			    break;
			    
			case 9: // 나의 메모 삭제

			    memId = loginMember.get("memId");

			    memoController.deleteMemo(
			            scanner, memId, memoService, memoDao);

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