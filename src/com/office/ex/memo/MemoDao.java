package com.office.ex.memo;

import java.util.HashMap;
import java.util.ArrayList;

public class MemoDao {

    // DB 통신 업무

    HashMap<String, ArrayList<MemoDto>> memos
        = new HashMap<String, ArrayList<MemoDto>>();
    
    int memoNo = 1;

	public int insertNewMemo(MemoDto memoDto) {
		
		String memId = memoDto.getMemId();
		
        // 해당 회원의 메모 목록이 존재하는지 확인
		if(!memos.containsKey(memId)) {
			
			memos.put(memId, new ArrayList<MemoDto>());
			
		}
		
        // 메모 번호 부여
        memoDto.setMemoNo(memoNo);
        memoNo++;

        // 해당 회원의 메모 목록에 메모 추가
        memos.get(memId).add(memoDto);

        return 1;

	}

	public ArrayList<MemoDto> selectMemos(String memId) {
		
	    if (memos.containsKey(memId)) {

	        return memos.get(memId);

	    }

	    return new ArrayList<MemoDto>();
	}
	
	// 메모 번호 검색
	public int searchMemo(String memId, int memoNo) {

	    ArrayList<MemoDto> myMemos = selectMemos(memId);

	    for (int i = 0; i < myMemos.size(); i++) {

	        if (myMemos.get(i).getMemoNo() == memoNo) {

	            return 1;
	        }
	    }

	    return 0;
	}
	
	// 나의 메모 수정
	public int updateMemo(MemoDto memoDto) {

	    String memId = memoDto.getMemId();

	    ArrayList<MemoDto> myMemos = selectMemos(memId);

	    for (int i = 0; i < myMemos.size(); i++) {

	        if (myMemos.get(i).getMemoNo() == memoDto.getMemoNo()) {

	            myMemos.get(i).setMemoTitle(memoDto.getMemoTitle());
	            myMemos.get(i).setMemoContent(memoDto.getMemoContent());

	            return 1; // 수정 성공
	        }
	    }

	    return 0; // 수정 실패
	}
	
	// 나의 메모 삭제
	public int deleteMemo(String memId, int memoNo) {

	    ArrayList<MemoDto> myMemos = selectMemos(memId);

	    for (int i = 0; i < myMemos.size(); i++) {

	        if (myMemos.get(i).getMemoNo() == memoNo) {

	            myMemos.remove(i);

	            return 1; // 삭제 성공
	        }
	    }

	    return 0; // 삭제 실패
	}

}