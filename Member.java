public class Member extends User {
 
    public Member(String name) {
        super(name);
    }
 
    public void borrowBook(Book book) {
        if (!book.isBorrowed()) {
            book.borrowBook();
            System.out.println(name + " borrowed " + book.getTitle());
        } else {
            System.out.println("Book already borrowed.");
        }
    }
}