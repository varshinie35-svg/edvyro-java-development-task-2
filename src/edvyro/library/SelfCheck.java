package edvyro.library;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Supplier;

/** Quick checks without a test library:  java -cp out edvyro.library.SelfCheck   (run from the project folder) */
public class SelfCheck {
    private static int passed;
    private static int failed;
    private static final LocalDate TODAY = LocalDate.of(2026, 12, 7);

    public static void main(String[] args) throws Exception {
        LoadResult sample = CsvStore.load(Path.of("data/library-records-sample.csv"));
        check("sample file: 6 books, no warnings", () -> sample.books().size() == 6 && sample.warnings().isEmpty());
        check("B002 is borrowed by M014, due 2026-09-05", () -> {
            Book b = sample.books().get(1);
            return b.getStatus() == Status.BORROWED && "M014".equals(b.getBorrowerId()) && LocalDate.of(2026, 9, 5).equals(b.getDueDate());
        });
        LoadResult test = CsvStore.load(Path.of("data/library-records-test.csv"));
        check("test file: 19 good books and 6 warnings", () -> test.books().size() == 19 && test.warnings().size() == 6);
        check("duplicate B003 keeps the first title", () -> test.books().stream().filter(b -> b.getId().equals("B003")).map(Book::getTitle).toList()
                .equals(List.of("Introduction to Algorithms")));
        check("missing file: no books, one warning", () -> {
            LoadResult r = CsvStore.load(Path.of("data/no-such-file.csv"));
            return r.books().isEmpty() && r.warnings().size() == 1;
        });

        Library lib = new Library(sample.books());
        check("borrow B001 today: due 2026-12-21", () -> lib.borrow("B001", "M101", TODAY).getDueDate().equals(LocalDate.of(2026, 12, 21)));
        check("borrowing B001 again is refused", () -> refused(() -> lib.borrow("B001", "M102", TODAY)));
        check("bad member ID is refused", () -> refused(() -> lib.borrow("B003", "101", TODAY)));
        check("unknown book is refused", () -> refused(() -> lib.borrow("B999", "M101", TODAY)));
        check("returning an available book is refused", () -> refused(() -> lib.giveBack("B005")));
        check("returning B002 makes it available", () -> {
            Book b = lib.giveBack("B002");
            return b.isAvailable() && b.getBorrowerId() == null && b.getDueDate() == null;
        });
        check("search ignores case", () -> ids(lib.search("clean")).equals(List.of("B002")) && ids(lib.search("TANENBAUM")).equals(List.of("B006")));
        check("overdue on 2026-12-07 is B004 only (B002 was returned)", () -> ids(lib.overdue(TODAY)).equals(List.of("B004")));

        Path tmp = Files.createTempFile("library", ".csv");
        CsvStore.save(tmp, lib.all());
        LoadResult again = CsvStore.load(tmp);
        check("save then load gives the same books", () -> again.books().equals(lib.all()) && again.warnings().isEmpty());
        Files.deleteIfExists(tmp);

        System.out.printf("%n%d passed, %d failed%n", passed, failed);
        System.exit(failed == 0 ? 0 : 1);
    }

    private static List<String> ids(List<Book> books) {
        return books.stream().map(Book::getId).toList();
    }

    private static boolean refused(Runnable action) {
        try {
            action.run();
            return false;
        } catch (LibraryException expected) {
            return true;
        }
    }

    private static void check(String name, Supplier<Boolean> test) {
        boolean ok;
        String detail = "";
        try {
            ok = test.get();
        } catch (RuntimeException e) {
            ok = false;
            detail = "  (" + e.getClass().getSimpleName() + ": " + e.getMessage() + ")";
        }
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS  " : "FAIL  ") + name + detail);
    }
}
