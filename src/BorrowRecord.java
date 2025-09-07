import java.time.LocalDate;

public class BorrowRecord {
    String bookId;
    String readerId;
    private LocalDate borrowDate;
    private LocalDate returnDate;

    public BorrowRecord(String bookId, String readerId) {
        this.bookId = bookId;
        this.readerId = readerId;
        this.borrowDate = LocalDate.now();
    }

    public void returnBook() {
        this.returnDate = LocalDate.now();
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    @Override
    public String toString() {
        return "BookID: " + bookId + ", ReaderID: " + readerId +
                ", Borrowed: " + borrowDate +
                (returnDate != null ? ", Returned: " + returnDate : "");
    }
}
