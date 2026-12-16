package edvyro.library;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Scanner;

/** Console screens for the library. Run: java -cp out edvyro.library.Main data/library-records-sample.csv */
public class LibraryApp {
    private final Path file;
    private final Library library;
    private final Scanner in = new Scanner(System.in);

    public LibraryApp(Path file) {
        this.file = file;
        LoadResult result = CsvStore.load(file);
        result.warnings().forEach(w -> System.out.println("Warning: " + w));
        this.library = new Library(result.books());
        System.out.println("Loaded " + result.books().size() + " books from " + file);
    }

    public void run() {
        while (true) {
            System.out.println();
            System.out.println("1) List  2) Search  3) Borrow  4) Return  5) Overdue  0) Save and exit");
            String choice = ask("Choose: ");
            try {
                switch (choice) {
                    case "1" -> library.all().forEach(System.out::println);
                    case "2" -> library.search(ask("Title or author contains: ")).forEach(System.out::println);
                    case "3" -> System.out.println("Due back on " + library.borrow(ask("Book ID: ").toUpperCase(), ask("Member ID: ").toUpperCase(), LocalDate.now()).getDueDate());
                    case "4" -> System.out.println("Returned: " + library.giveBack(ask("Book ID: ").toUpperCase()).getTitle());
                    case "5" -> library.overdue(LocalDate.now()).forEach(System.out::println);
                    case "0" -> {
                        CsvStore.save(file, library.all());
                        System.out.println("Saved to " + file);
                        return;
                    }
                    default -> System.out.println("Please type 0-5.");
                }
            } catch (LibraryException e) {
                System.out.println("Not done: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Could not save: " + e.getMessage());
            }
        }
    }

    private String ask(String prompt) {
        System.out.print(prompt);
        return in.hasNextLine() ? in.nextLine().trim() : "0";
    }
}
