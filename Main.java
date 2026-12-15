import java.io.FileNotFoundException;

//code to show the total amount of books
public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Library library = new Library();

        library.loadBooks("librarybooks.txt");

        System.out.println("Total books: " + library.getAllBooks().size());
    }
}