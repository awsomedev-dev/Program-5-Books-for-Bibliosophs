import java.util.List;
import java.util.ArrayList;

public class Book {

    // Private variables
    private String title;
    private String author;
    private int id;
    private List<String> keywords;

    // Default constructor
    public Book() {
        title = "";
        author = "";
        id = 0;
        keywords = new ArrayList<>();
    }

    // Constructor with all the variables
    public Book(String title, String author, int id, List<String> keywords) {
        this.title = title;
        this.author = author;
        this.id = id;
        this.keywords = new ArrayList<>(keywords);
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getId() {
        return id;
    }

    public List<String> getKeywords() {
        return new ArrayList<>(keywords);
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setKeywords(List<String> keywords) {
        this.keywords = new ArrayList<>(keywords);
    }
}
