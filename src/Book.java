public class Book {
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;
    private Genre genre;

    public Book(String title, String author, String isbn, int publicationYear, Genre genre) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.genre = genre;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getAuthor() {
        return author;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    @Override
    public String toString() {
        return "\nTitle: " + title +
                "\nAuthor: " + author +
                "\nISBN: " + isbn +
                "\nYear: " + publicationYear +
                "\nGenre: " + genre +
                "\n-------------------------";
    }
}

