public class Main {
 
    public static void main(String[] args) {
 
        LibraryUtils.printLine();
        System.out.println("LIBRARY MANAGEMENT SYSTEM");
        LibraryUtils.printLine();
 
        // Create the library
        Library library = new Library();
 
        // Librarian adds books
        Librarian librarian = new Librarian("Anna");
 
        Book book1 = new Book("Java Programming", "James Gosling");
        Book book2 = new Book("Data Structures", "Mark Weiss");
        Book book3 = new Book("Operating Systems", "Andrew Tanenbaum");
 
        librarian.addBookToLibrary(library, book1);
        librarian.addBookToLibrary(library, book2);
        librarian.addBookToLibrary(library, book3);
 
        // Show available books
        library.showAvailableBooks();
 
        // Create a member
        Member member = new Member("Tim");
 
        // Member borrows a book
        Book borrowedBook = library.findBook("Java Programming");
        if (borrowedBook != null) {
            member.borrowBook(borrowedBook);
        }
 
        // Show updated available books
        library.showAvailableBooks();
 
        LibraryUtils.printLine();
    }
}