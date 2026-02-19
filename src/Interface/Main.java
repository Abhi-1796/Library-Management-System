package Interface;

import Logic.Library;
import Model.Book;

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Library myLibrary = new Library();
        Scanner sc = new Scanner(System.in);

        Boolean running = true;

        System.out.println("****/Welcome to the library system/****");
        try{
            while (running){
                System.out.println("\n1.Add Books.");
                System.out.println("2.View All Books.");
                System.out.println("3.Search Books.");
                System.out.println("4.Delete Books.");
                System.out.println("5.Exit.");
                System.out.print("\nEnter the Number For Service:");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice){
                    case 1:
                        System.out.println("Enter Title:");
                        String title = sc.nextLine();
                        System.out.println("Enter the Author:");
                        String author = sc.nextLine();
                        myLibrary.addBook(new Book(title,author));
                        System.out.println("Book Added successfully!");
                        break;

                    case 2:
                        myLibrary.showAllBooks();
                        break;

                    case 3:
                        System.out.println("Enter the title to search:");
                        String searchTitle = sc.nextLine();
                        myLibrary.searchBooks(searchTitle);
                        break;

                    case 4:
                        System.out.println("Delete the Book");
                        String deleteTitle = sc.nextLine();
                        myLibrary.deleteBook(deleteTitle);
                        break;

                    case 5:
                        running = false;
                        System.out.println("GoodBye!");
                        break;

                    default:
                        System.out.println("Invalid Option-Choose Correct Option:1,2,3 & 4");
                }

            }

        } catch (Exception e) {
            System.out.println("You have entered the wrong input.");
        }

        sc.close();
    }
}
