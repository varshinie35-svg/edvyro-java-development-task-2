package edvyro.library;

import java.util.List;

/** What load() found: the good books, and one warning per problem (missing file, bad row, duplicate ID). */
public record LoadResult(List<Book> books, List<String> warnings) {
}
