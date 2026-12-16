package edvyro.library;

import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        Path file = Path.of(args.length > 0 ? args[0] : "data/library-records-sample.csv");
        new LibraryApp(file).run();
    }
}
