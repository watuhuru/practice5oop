package practice5;

/** Пример собственной реализации Comparable: сравнение книг. */
public class Book implements Comparable<Book> {
    private final String title;
    private final String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    @Override
    public int compareTo(Book other) {
        int byTitle = title.compareToIgnoreCase(other.title);
        if (byTitle != 0) return byTitle;
        return author.compareToIgnoreCase(other.author);
    }

    @Override
    public String toString() {
        return title + " — " + author;
    }
}
