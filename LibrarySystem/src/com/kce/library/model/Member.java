package com.kce.library.model;

import java.util.ArrayList;

public class Member {

    public int memberId;
    public String name;

    public ArrayList<BorrowRecord> borrowedBooks = new ArrayList<>();
    public int totalBorrowed = 0;

    public Member(int memberId,String name){
        this.memberId = memberId;
        this.name = name;
    }
}