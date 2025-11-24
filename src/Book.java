public class Book {
    private String title;
    private String author;
    private int year_published;
    private String genre;

    public Book() {
    }

    public Book(String title, String author, int year_published, String genre) {
        this.title = title;
        this.author = author;
        this.year_published = year_published;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthorName() {
        return author;
    }

    public void setAuthorName(String authorName) {
        this.author = authorName;
    }

    public int getYear() {
        return year_published;
    }

    public void setYear(int year) {
        this.year_published = year;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", year_published=" + year_published +
                ", genre='" + genre + '\'' +
                '}';
    }
}
