package edvyro.library;

import java.time.LocalDate;
import java.util.Objects;

/** One book. Borrower and due date are null while the book is available. */
public class Book {
    private final String id;
    private final String title;
    private final String author;
    private final String category;
    private final int year;
    private Status status;
    private String borrowerId;
    private LocalDate dueDate;

    public Book(String id, String title, String author, String category, int year, Status status, String borrowerId, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.year = year;
        this.status = status;
        this.borrowerId = borrowerId;
        this.dueDate = dueDate;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public int getYear() { return year; }
    public Status getStatus() { return status; }
    public String getBorrowerId() { return borrowerId; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isAvailable() { return status == Status.AVAILABLE; }

    /** Only Library should call these two: it checks the rules first. */
    void markBorrowed(String memberId, LocalDate due) {
        this.status = Status.BORROWED;
        this.borrowerId = memberId;
        this.dueDate = due;
    }

    void markReturned() {
        this.status = Status.AVAILABLE;
        this.borrowerId = null;
        this.dueDate = null;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Book b)) return false;
        return year == b.year && id.equals(b.id) && title.equals(b.title) && author.equals(b.author) && category.equals(b.category)
                && status == b.status && Objects.equals(borrowerId, b.borrowerId) && Objects.equals(dueDate, b.dueDate);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        String loan = isAvailable() ? "available" : "borrowed by " + borrowerId + ", due " + dueDate;
        return String.format("%-5s %-40s %-30s %s", id, title, author, loan);
    }
}
