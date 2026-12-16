package edvyro.library;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Library {

    public static final int LOAN_DAYS = 14;

    private final Map<String, Book> books = new LinkedHashMap<>();

    public Library(Collection<Book> initial) {
        for (Book b : initial) {
            books.put(b.getId(), b);
        }
    }

    public List<Book> all() {
        return new ArrayList<>(books.values());
    }

    public Optional<Book> find(String id) {
        return Optional.ofNullable(books.get(id));
    }

    public Book borrow(String bookId, String memberId, LocalDate today) {

        Book book = books.get(bookId);

        if (book == null) {
            throw new LibraryException("Book not found: " + bookId);
        }

        if (!book.isAvailable()) {
            throw new LibraryException("Book is already borrowed");
        }

        if (memberId == null || !memberId.matches("M\\d{3}")) {
            throw new LibraryException("Invalid member ID");
        }

        LocalDate dueDate = today.plusDays(LOAN_DAYS);

        book.markBorrowed(memberId, dueDate);

        return book;
    }

    public Book giveBack(String bookId) {

        Book book = books.get(bookId);

        if (book == null) {
            throw new LibraryException("Book not found: " + bookId);
        }

        if (book.isAvailable()) {
            throw new LibraryException("Book is already available");
        }

        book.markReturned();

        return book;
    }

    public List<Book> search(String text) {

        List<Book> results = new ArrayList<>();

        if (text == null) {
            return results;
        }

        String keyword = text.toLowerCase();

        for (Book book : books.values()) {

            if (book.getTitle().toLowerCase().contains(keyword)
                    || book.getAuthor().toLowerCase().contains(keyword)) {

                results.add(book);
            }
        }

        return results;
    }

    public List<Book> overdue(LocalDate today) {

        List<Book> results = new ArrayList<>();

        for (Book book : books.values()) {

            if (!book.isAvailable()
                    && book.getDueDate() != null
                    && book.getDueDate().isBefore(today)) {

                results.add(book);
            }
        }

        results.sort(
                Comparator.comparing(Book::getDueDate)
        );

        return results;
    }
}