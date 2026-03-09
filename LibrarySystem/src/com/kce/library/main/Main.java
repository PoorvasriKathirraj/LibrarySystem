package com.kce.library.main;

import java.util.Scanner;
import com.kce.library.service.LibraryService;

public class Main {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        LibraryService service = new LibraryService();

        int choice;

        do{

            System.out.println("\n---- Library Menu ----");
            System.out.println("1 Add Book");
            System.out.println("2 Register Member");
            System.out.println("3 Borrow Book");
            System.out.println("4 Return Book");
            System.out.println("5 Search Book");
            System.out.println("6 Member Report");
            System.out.println("7 Book Report");
            System.out.println("8 Top Borrowers");
            System.out.println("9 Exit");

            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch(choice){

                case 1: service.addBook(); break;
                case 2: service.registerMember(); break;
                case 3: service.borrowBook(); break;
                case 4: service.returnBook(); break;
                case 5: service.searchBook(); break;
                case 6: service.memberReport(); break;
                case 7: service.bookReport(); break;
                case 8: service.topBorrowers(); break;
            }

        }while(choice!=9);

        System.out.println("Thank you!");
    }
}