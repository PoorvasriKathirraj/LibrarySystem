package com.kce.library.service;

import java.util.*;
import java.time.LocalDate;

import com.kce.library.model.*;
import com.kce.library.util.DataStore;

public class LibraryService {

    Scanner sc = new Scanner(System.in);

    public void addBook(){

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for(Book b:DataStore.books){
            if(b.bookId==id){
                System.out.println("Book ID already exists!");
                return;
            }
        }

        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        System.out.print("Enter Copies: ");
        int copies = sc.nextInt();

        DataStore.books.add(new Book(id,title,author,copies));

        System.out.println("Book Added Successfully!");
    }

    public void registerMember(){

        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for(Member m:DataStore.members){
            if(m.memberId==id){
                System.out.println("Member ID already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        DataStore.members.add(new Member(id,name));

        System.out.println("Member Registered!");
    }

    public void borrowBook(){

        System.out.print("Enter Member ID: ");
        int memberId = sc.nextInt();

        System.out.print("Enter Book ID: ");
        int bookId = sc.nextInt();

        Member member = findMember(memberId);
        Book book = findBook(bookId);

        if(member==null || book==null){
            System.out.println("Member or Book not found!");
            return;
        }

        if(member.borrowedBooks.size()>=3){
            System.out.println("Member already borrowed 3 books!");
            return;
        }

        if(book.availableCopies<=0){
            System.out.println("No copies available!");
            return;
        }

        for(BorrowRecord br:member.borrowedBooks){
            if(br.book.bookId==bookId){
                System.out.println("Book already borrowed!");
                return;
            }
        }

        BorrowRecord record = new BorrowRecord(book);

        member.borrowedBooks.add(record);
        member.totalBorrowed++;

        book.availableCopies--;

        System.out.println("Book Borrowed Successfully!");
    }

    public void returnBook(){

        System.out.print("Enter Member ID: ");
        int memberId = sc.nextInt();

        System.out.print("Enter Book ID: ");
        int bookId = sc.nextInt();

        Member member = findMember(memberId);

        if(member==null){
            System.out.println("Member not found!");
            return;
        }

        BorrowRecord found=null;

        for(BorrowRecord br:member.borrowedBooks){
            if(br.book.bookId==bookId){
                found=br;
                break;
            }
        }

        if(found==null){
            System.out.println("This member didn't borrow this book!");
            return;
        }

        LocalDate today = LocalDate.now();

        if(today.isAfter(found.dueDate)){
            long days = java.time.temporal.ChronoUnit.DAYS.between(found.dueDate,today);
            System.out.println("Fine: Rs."+(days*2));
        }

        found.book.availableCopies++;

        member.borrowedBooks.remove(found);

        System.out.println("Book Returned!");
    }

    public void searchBook(){

        sc.nextLine();

        System.out.print("Enter keyword: ");
        String key = sc.nextLine().toLowerCase();

        for(Book b:DataStore.books){

            if(b.title.toLowerCase().contains(key) ||
               b.author.toLowerCase().contains(key)){

                System.out.println(b.bookId+" | "+b.title+" | "+b.author+" | Available:"+b.availableCopies);
            }
        }
    }

    public void memberReport(){

        System.out.print("Enter Member ID: ");
        int id = sc.nextInt();

        Member m = findMember(id);

        if(m==null){
            System.out.println("Member not found!");
            return;
        }

        for(BorrowRecord br:m.borrowedBooks){

            System.out.println("Book: "+br.book.title+
                    " Borrow Date:"+br.borrowDate+
                    " Due:"+br.dueDate);
        }
    }

    public void bookReport(){

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        Book book = findBook(id);

        if(book==null){
            System.out.println("Book not found!");
            return;
        }

        System.out.println("Available Copies: "+book.availableCopies);

        for(Member m:DataStore.members){

            for(BorrowRecord br:m.borrowedBooks){

                if(br.book.bookId==id){
                    System.out.println("Borrowed by: "+m.name);
                }
            }
        }
    }

    public void topBorrowers(){

        DataStore.members.sort((a,b)->b.totalBorrowed-a.totalBorrowed);

        for(Member m:DataStore.members){
            System.out.println(m.name+" | Total Borrowed: "+m.totalBorrowed);
        }
    }

    private Book findBook(int id){

        for(Book b:DataStore.books){
            if(b.bookId==id)
                return b;
        }
        return null;
    }

    private Member findMember(int id){

        for(Member m:DataStore.members){
            if(m.memberId==id)
                return m;
        }
        return null;
    }
}