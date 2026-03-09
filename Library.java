import java.util.*;

public class Library{

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book){
        books.add(book);
        System.out.println(book.getTitle() + "added to library.");
    }

    public void showAvailableBooks(){
        
        System.out.println("\nAvailable Books:");
        for(Book book: books){
            if(!bookisBorrowed()){
                System.out.println("-" + book.getTitle());
            }
        }

        return null;
    }
}