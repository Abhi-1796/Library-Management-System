package Logic;

import Model.Book;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books = new ArrayList<>();

    public void addBook(Book book){
        books.add(book);
    }
    public void showAllBooks(){
        for(Book b: books){
            System.out.println("The title name is:"+b.getTitle());
            System.out.println("The Author name is:"+b.getAuthor());
        }
    }
    public void searchBooks(String searchTitle){
        boolean  found = false;
        for(Book b:books){
            if(b.getTitle().equalsIgnoreCase(searchTitle)){
                System.out.println("Book Found!");
                System.out.println("Book Title:"+b.getTitle());
                System.out.println("Book Author:"+b.getAuthor());
                System.out.println("Status:"+(b.isAvailable()?"Avilable":"Checking"));
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("No Book Found With This Title:"+searchTitle);
        }

    }
}
