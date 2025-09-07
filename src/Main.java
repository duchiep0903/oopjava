import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryManager lib = new LibraryManager();

        while (true) {
            System.out.println("\n=== LIBRARY MENU ===");
            System.out.println("1. Add Book");
            System.out.println("2. Show Books");
            System.out.println("3. Add Reader");
            System.out.println("4. Show Readers");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Show Borrow Records");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1 -> {
                    System.out.print("Book ID: ");
                    String id = sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    lib.addBook(new Book(id, title, author));
                }
                case 2 -> lib.showBooks();
                case 3 -> {
                    System.out.print("Reader ID: ");
                    String id = sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    lib.addReader(new Reader(id, name));
                }
                case 4 -> lib.showReaders();
                case 5 -> {
                    System.out.print("Book ID: ");
                    String bookId = sc.nextLine();
                    System.out.print("Reader ID: ");
                    String readerId = sc.nextLine();
                    lib.borrowBook(bookId, readerId);
                }
                case 6 -> {
                    System.out.print("Book ID: ");
                    String bookId = sc.nextLine();
                    System.out.print("Reader ID: ");
                    String readerId = sc.nextLine();
                    lib.returnBook(bookId, readerId);
                }
                case 7 -> lib.showBorrowRecords();
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
