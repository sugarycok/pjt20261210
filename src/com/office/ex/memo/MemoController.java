package com.office.ex.memo;

import java.util.Scanner;
import java.util.ArrayList;

public class MemoController {

    // 사용자 요청 분석

    // 메모 작성
    public void writeMemo(Scanner scanner, String memId,
            MemoService memoService, MemoDao memoDao) {

        System.out.println("Input memo TITLE!!");
        String memoTitle = scanner.nextLine();

        System.out.println("Input memo CONTENT!!");
        String memoContent = scanner.nextLine();

        // 메모 정보 생성
        MemoDto memoDto = new MemoDto(
                0, memId, memoTitle, memoContent);

        // 메모 작성 요청
        int resultForWrite = memoService.writeMemo(memoDto, memoDao);

        if (resultForWrite > 0) {

            System.out.println("MEMO WRITE SUCCESS!!");

        } else {

            System.out.println("MEMO WRITE FAIL!!");

        }

    }
    
 // 나의 메모 조회
    public void readMemo(String memId,
            MemoService memoService, MemoDao memoDao) {

        ArrayList<MemoDto> resultForRead
            = memoService.readMemo(memId, memoDao);

        if (resultForRead.isEmpty()) {

            System.out.println("NO MEMOS!!");

        } else {

            System.out.println("========== MY MEMOS ==========");

            for (int i = 0; i < resultForRead.size(); i++) {

                System.out.println("MEMO NO : "
                        + resultForRead.get(i).getMemoNo());

                System.out.println("MEMO ID : "
                        + resultForRead.get(i).getMemId());

                System.out.println("MEMO TITLE : "
                        + resultForRead.get(i).getMemoTitle());

                System.out.println("MEMO CONTENT : "
                        + resultForRead.get(i).getMemoContent());

                System.out.println("------------------------------");

            }

        }

    }

 // 나의 메모 수정
    public void modifyMemo(Scanner scanner, String memId,
            MemoService memoService, MemoDao memoDao) {

        // 나의 메모 조회
        ArrayList<MemoDto> myMemos = memoService.readMemo(memId, memoDao);

        if (myMemos.isEmpty()) {

            System.out.println("NO MEMOS!!");

            return;
        }

        // 수정할 메모 목록 출력
        readMemo(memId, memoService, memoDao);

        System.out.println("Input memo NO!!");
        int memoNo = scanner.nextInt();

        // 남아 있는 줄바꿈 제거
        scanner.nextLine();

        // 수정할 메모가 존재하는지 확인
        int resultForSearch = memoService.searchMemo(
                memId, memoNo, memoDao);

        if (resultForSearch > 0) {

            System.out.println("Input new memo TITLE!!");
            String memoTitle = scanner.nextLine();

            System.out.println("Input new memo CONTENT!!");
            String memoContent = scanner.nextLine();

            MemoDto memoDto = new MemoDto(
                    memoNo, memId, memoTitle, memoContent);

            int resultForModify = memoService.modifyMemo(memoDto, memoDao);

            if (resultForModify > 0) {

                System.out.println("MEMO MODIFY SUCCESS!!");

            } else {

                System.out.println("MEMO MODIFY FAIL!!");

            }

        } else {

            System.out.println("MEMO NOT FOUND!!");

        }
    }
    
 // 나의 메모 삭제
    public void deleteMemo(Scanner scanner, String memId,
            MemoService memoService, MemoDao memoDao) {

        // 나의 메모 목록 가져오기
        ArrayList<MemoDto> myMemos = memoService.readMemo(memId, memoDao);

        if (myMemos.isEmpty()) {

            System.out.println("NO MEMOS!!");

            return;
        }

        // 나의 메모 목록 출력
        readMemo(memId, memoService, memoDao);

        // 삭제할 메모 번호 입력
        System.out.println("Input memo NO!!");
        int memoNo = scanner.nextInt();

        // 메모 삭제 요청
        int resultForDelete = memoService.deleteMemo(
                memId, memoNo, memoDao);

        if (resultForDelete > 0) {

            System.out.println("MEMO DELETE SUCCESS!!");

        } else {

            System.out.println("MEMO DELETE FAIL!!");

        }
    }

}