import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Set;
import java.io.File;
import java.io.FileNotFoundException;

public class Library {

    // Private book variable
    private List<Book> books;

    // Default constructor
    public Library() {
        books = new ArrayList<>();
    }

    // Constructor that accepts a list of books
    public Library(List<Book> books) {
        this.books = new ArrayList<>(books);
    }

    // Load books from a file
    public void loadBooks(String filename) throws FileNotFoundException {

        Scanner input = new Scanner(new File(filename));

        int numberOfBooks = Integer.parseInt(input.nextLine());

        for (int i = 0; i < numberOfBooks; i++) {

            int id = Integer.parseInt(input.nextLine());

            String title = input.nextLine();

            String author = input.nextLine();

            String keywordLine = input.nextLine();

            String[] keywordArray = keywordLine.split(",");

            List<String> keywords = new ArrayList<>();

            for (String keyword : keywordArray) {
                keywords.add(keyword.trim());
            }

            Book book = new Book(title, author, id, keywords);

            books.add(book);
        }

        input.close();
    }

    // Return a copy of all books
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    // Remove a book
    public void removeBook(Book book) {
        books.remove(book);
    }

    // Find a book by ID
    public Book getBookById(int id) {

        for (Book book : books) {

            if (book.getId() == id) {
                return book;
            }
        }

        return null;
    }

    // Get all unique keywords
    public List<String> getAllKeywords() {

        List<String> allKeywords = new ArrayList<>();

        for (Book book : books) {
            allKeywords.addAll(book.getKeywords());
        }

        Set<String> keywordSet = Set.copyOf(allKeywords);

        return new ArrayList<>(keywordSet);
    }

    // Find books by author
    public List<Book> getAllBooksByAuthor(String author) {

        List<Book> results = new ArrayList<>();

        for (Book book : books) {

            if (book.getAuthor().equalsIgnoreCase(author)) {
                results.add(book);
            }
        }

        return results;
    }

    // Find books by keyword
    public List<Book> getAllBooksWithKeyword(String keyword) {

        List<Book> results = new ArrayList<>();

        for (Book book : books) {

            for (String bookKeyword : book.getKeywords()) {

                if (bookKeyword.equalsIgnoreCase(keyword)) {
                    results.add(book);
                    break;
                }
            }
        }

        return results;
    }

    // Find books with a matching title 
    public List<Book> getAllBooksWithTitleLike(String search) {

        List<Book> results = new ArrayList<>();

        for (Book book : books) {

            if (book.getTitle().toLowerCase().contains(search.toLowerCase())) {
                results.add(book);
            }
        }

        return results;
    }
}
