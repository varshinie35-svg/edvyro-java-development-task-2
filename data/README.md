# Data files

- `library-records-sample.csv`: the 6-book sample from the brief.
- `library-records-test.csv`: 19 good rows and 6 broken ones, on purpose:
  - B009: bad date
  - B003: duplicate id
  - B015: wrong number of columns
  - B018: unknown status
  - B020: borrowed without borrower or due date
  - B022: bad year
  - and one blank line (skip it quietly).

Your loader must keep the good rows and report each broken one by line number.
