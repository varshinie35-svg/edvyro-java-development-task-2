package edvyro.library;

/** A rule was broken (book not found, already borrowed, not borrowed, bad member ID). The message is for the user. */
public class LibraryException extends RuntimeException {
    public LibraryException(String message) {
        super(message);
    }
}
