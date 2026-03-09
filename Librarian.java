public class Librarian extends User {
 
    public Librarian(String name) {
        super(name);
    }
 
    public void addBookToLibrary(Library library, Book book) {
        library.addBook(book);
    }
}