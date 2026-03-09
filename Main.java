public class Main {

    public static void main(String[] args) {

        System.out.println("=== SIMPLE LIBRARY SYSTEM ===");

        Book book1 = new Book("Java Programming", "James Gosling");
        Book book2 = new Book("Data Structures", "Mark Weiss");

        User user = new User("Tim");

        book1.displayBook();
        book2.displayBook();

        user.displayUser();
    }
}