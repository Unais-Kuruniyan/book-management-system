import java.util.*;
import java.util.stream.Collectors;

public class BookService {

    private List<Book> books = new ArrayList<>(
            List.of(
                    new Book("Atomic Habits", "James Clear", "9780735211292", 2018, Genre.FICTION),
                    new Book("The Alchemist", "Paulo Coelho", "9780061122415", 1988, Genre.FICTION),
                    new Book("A Brief History of Time", "Stephen Hawking", "9780553380163", 1988, Genre.SCIENCE),
                    new Book("The Art of War", "Sun Tzu", "9781599869773", -500, Genre.HISTORY),
                    new Book("Clean Code", "Robert C. Martin", "9780132350884", 2008, Genre.TECHNOLOGY)
            )
    );



    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }


    public void removeBookByIsbn(String isbn) throws BookNotFoundException {
        Optional<Book> bookToRemove = books.stream()
                .filter(b -> b.getIsbn().equals(isbn))
                .findFirst();

        if (bookToRemove.isPresent()) {
            books.remove(bookToRemove.get());
            System.out.println("Book removed successfully!");
        } else {
            throw new BookNotFoundException("Book with ISBN " + isbn + " not found.");
        }
    }


    public List<Book> findBooksByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    public void listBooksSortedByYear() {
        books.stream()
                .sorted(Comparator.comparingInt(Book::getPublicationYear))
                .forEach(System.out::println);
    }

    public void listAll() {
        if (books.isEmpty()) {
            System.out.println("No books in the list.");
            return;
        }
        books.forEach(System.out::println);
    }
}
