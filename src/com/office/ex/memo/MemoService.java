package com.office.ex.memo;

import java.util.ArrayList;

public class MemoService {

    // 비즈니스 업무

    // 메모 작성
    public int writeMemo(MemoDto memoDto, MemoDao memoDao) {

        int result = memoDao.insertNewMemo(memoDto);

        return result;

    }
    
    // 나의 메모 조회
    public ArrayList<MemoDto> readMemo(String memId, MemoDao memoDao){
    	
        ArrayList<MemoDto> result = memoDao.selectMemos(memId);
        
        return result;
    	
    }
    
    // 메모 번호 검색
    public int searchMemo(String memId, int memoNo, MemoDao memoDao) {

        int result = memoDao.searchMemo(memId, memoNo);

        return result;
    }

    // 나의 메모 수정
    public int modifyMemo(MemoDto memoDto, MemoDao memoDao) {

        int result = memoDao.updateMemo(memoDto);

        return result;
    }
    
 // 나의 메모 삭제
    public int deleteMemo(String memId, int memoNo, MemoDao memoDao) {

        int result = memoDao.deleteMemo(memId, memoNo);

        return result;
    }

}