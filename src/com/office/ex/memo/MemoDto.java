package com.office.ex.memo;

public class MemoDto {

    private int memoNo;
    private String memId;
    private String memoTitle;
    private String memoContent;

    // 기본 생성자
    public MemoDto() {

    }

    // 매개변수가 있는 생성자
    public MemoDto(int memoNo, String memId,
            String memoTitle, String memoContent) {

        this.memoNo = memoNo;
        this.memId = memId;
        this.memoTitle = memoTitle;
        this.memoContent = memoContent;
    }

    public int getMemoNo() {
        return memoNo;
    }

    public void setMemoNo(int memoNo) {
        this.memoNo = memoNo;
    }

    public String getMemId() {
        return memId;
    }

    public void setMemId(String memId) {
        this.memId = memId;
    }

    public String getMemoTitle() {
        return memoTitle;
    }

    public void setMemoTitle(String memoTitle) {
        this.memoTitle = memoTitle;
    }

    public String getMemoContent() {
        return memoContent;
    }

    public void setMemoContent(String memoContent) {
        this.memoContent = memoContent;
    }

}