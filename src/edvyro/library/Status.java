package edvyro.library;

/** The two states in the file: "available" and "borrowed". */
public enum Status {
    AVAILABLE, BORROWED;

    /** "available" -> AVAILABLE. Anything else -> IllegalArgumentException. */
    public static Status fromFile(String text) {
        return switch (text.trim().toLowerCase()) {
            case "available" -> AVAILABLE;
            case "borrowed" -> BORROWED;
            default -> throw new IllegalArgumentException("unknown status \"" + text + "\"");
        };
    }

    public String toFile() {
        return name().toLowerCase();
    }
}
