package com.kce.library.model;

import java.time.LocalDate;

public class BorrowRecord {

    public Book book;
    public LocalDate borrowDate;
    public LocalDate dueDate;

    public BorrowRecord(Book book){
        this.book = book;
        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(14);
    }
}