package edvyro.library;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class CsvStore {

    public static final String HEADER =
            "book_id,title,author,category,year,status,borrower_id,due_date";

    private CsvStore() {
    }

    public static LoadResult load(Path file) {

        List<Book> books = new ArrayList<>();
        List<String> warnings = new ArrayList<>();

        if (!Files.exists(file)) {
            warnings.add("File not found: " + file);
            return new LoadResult(books, warnings);
        }

        List<String> lines;

        try {
            lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        } catch (IOException e) {
            warnings.add("Could not read file: " + file);
            return new LoadResult(books, warnings);
        }

        Set<String> ids = new HashSet<>();

        for (int i = 1; i < lines.size(); i++) {

            String line = lines.get(i);

            if (line.isBlank()) {
                continue;
            }

            try {
                String[] columns = line.split(",", -1);

                Book book = parseRow(columns);

                if (!ids.add(book.getId())) {
                    warnings.add("Line " + (i + 1)
                            + ": Duplicate book ID: " + book.getId());
                    continue;
                }

                books.add(book);

            } catch (IllegalArgumentException | java.time.DateTimeException e) {
    warnings.add("Line " + (i + 1) + ": " + e.getMessage());
}
        }

        return new LoadResult(books, warnings);
    }

    static Book parseRow(String[] c) {

        if (c.length != 8) {
            throw new IllegalArgumentException("Expected 8 columns");
        }

        String id = c[0].trim();
        String title = c[1].trim();
        String author = c[2].trim();
        String category = c[3].trim();

        int year;

        try {
            year = Integer.parseInt(c[4].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid year");
        }

        Status status = Status.fromFile(c[5]);

        String borrower = c[6].trim();
        String dueText = c[7].trim();

        LocalDate dueDate = null;

        if (status == Status.BORROWED) {

            if (borrower.isEmpty()) {
                throw new IllegalArgumentException("Borrower ID is required");
            }

            if (dueText.isEmpty()) {
                throw new IllegalArgumentException("Due date is required");
            }

            dueDate = LocalDate.parse(dueText);

} else {

    if (!borrower.isEmpty() || !dueText.isEmpty()) {
        throw new IllegalArgumentException(
                "Available book cannot have borrower or due date");
    }

    borrower = null;
    dueDate = null;
}

        return new Book(
                id, title, author, category,
                year, status, borrower, dueDate
        );
    }

    public static void save(Path file, Collection<Book> books)
            throws IOException {

        List<String> lines = new ArrayList<>();
        lines.add(HEADER);

        for (Book book : books) {

            String borrower = "";
            String dueDate = "";

            if (!book.isAvailable()) {
                borrower = book.getBorrowerId();
                dueDate = book.getDueDate().toString();
            }

            lines.add(String.join(",",
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getCategory(),
                    String.valueOf(book.getYear()),
                    book.getStatus().toFile(),
                    borrower,
                    dueDate
            ));
        }

        Path parent = file.toAbsolutePath().getParent();

        if (parent != null) {
            Files.createDirectories(parent);
        }

        Path temp = file.resolveSibling(file.getFileName() + ".tmp");

        Files.write(temp, lines, StandardCharsets.UTF_8);

        try {
            Files.move(temp, file,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException e) {
            Files.move(temp, file,
                    StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
