public class Book {
    private String title;
    private String author;
    private String genre;
    private boolean isRead;

    public Book(String title, String author, String genre, boolean isRead) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isRead = isRead;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public boolean isRead() {
        return isRead;
    }

    public void setRead(boolean read) {
        isRead = read;
    }

    @Override
    public String toString() {
        return title + " by " + author + ", Genre: " + genre + ", Status: " + (isRead ? "read" : "unread");
    }
}
