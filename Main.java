public class Main {

    public static void main(String[] args) {

        System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===");

        
        Library library = new Library();

     
        Librarian librarian = new Librarian("Anna");

        Book book1 = new Book("Java Programming", "James Gosling");
        Book book2 = new Book("Data Structures", "Mark Weiss");
        Book book3 = new Book("Operating Systems", "Andrew Tanenbaum");

        librarian.addBookToLibrary(library, book1);
        librarian.addBookToLibrary(library, book2);
        librarian.addBookToLibrary(library, book3);

        library.showAvailableBooks();

        Member member = new Member("Tim");

        Book borrowedBook = library.findBook("Java Programming");
        if (borrowedBook != null) {
            member.borrowBook(borrowedBook);
        }

        library.showAvailableBooks();

        System.out.println("===CLOSING LIBRARY===");
    }
}