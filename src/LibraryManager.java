import java.util.*;

public class LibraryManager {
    private List<Book> books = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();
    private List<BorrowRecord> records = new ArrayList<>();

    public void addBook(Book b) {
        books.add(b);
        System.out.println("✅ Book added successfully!");
    }

    public void showBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        for (Book b : books) System.out.println(b);
    }

    public void addReader(Reader r) {
        readers.add(r);
        System.out.println("✅ Reader added successfully!");
    }

    public void showReaders() {
        if (readers.isEmpty()) {
            System.out.println("No readers found.");
            return;
        }
        for (Reader r : readers) System.out.println(r);
    }

    public void borrowBook(String bookId, String readerId) {
        Optional<Book> b = books.stream().filter(book -> book.getId().equals(bookId)).findFirst();
        if (b.isEmpty()) {
            System.out.println("❌ Book not found!");
            return;
        }
        if (!b.get().isAvailable()) {
            System.out.println("❌ Book is already borrowed!");
            return;
        }
        b.get().setAvailable(false);
        records.add(new BorrowRecord(bookId, readerId));
        System.out.println("✅ Book borrowed successfully!");
    }

    public void returnBook(String bookId, String readerId) {
        Optional<BorrowRecord> rec = records.stream()
                .filter(r -> r.bookId.equals(bookId) && r.readerId.equals(readerId) && !r.isReturned())
                .findFirst();
        if (rec.isEmpty()) {
            System.out.println("❌ Borrow record not found!");
            return;
        }
        rec.get().returnBook();
        books.stream().filter(book -> book.getId().equals(bookId)).findFirst().get().setAvailable(true);
        System.out.println("✅ Book returned successfully!");
    }

    public void showBorrowRecords() {
        if (records.isEmpty()) {
            System.out.println("No borrow records.");
            return;
        }
        for (BorrowRecord r : records) System.out.println(r);
    }
}
