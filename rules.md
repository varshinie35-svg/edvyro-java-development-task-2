# Library rules

## Loading

- [ ] Missing file: start with no books and say so.
- [ ] Bad rows are skipped with "Line N: reason"; good rows still load.
- [ ] Duplicate ID: keep the first, warn about the second.

## Borrowing

- [ ] Book must exist and be available.
- [ ] Member IDs look like M014.
- [ ] Due date = today + 14 days.

## Returning

- [ ] Book must exist and be borrowed.
- [ ] Borrower and due date are cleared.

## Saving

- [ ] Same columns and order as the input file.
- [ ] Write to a .tmp file, then move it into place.
- [ ] Loading what you saved gives the same books.

## Optional extension

- [ ] Search by title or author (ignore case).
- [ ] Overdue report: borrowed books due before today, earliest first.
