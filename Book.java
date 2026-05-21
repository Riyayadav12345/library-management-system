public class Book {
    private String title;
    private String author;
    private String genre;
    private boolean isIssued;
    private String issuedTo;

    public Book(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isIssued = false;
        this.issuedTo = null;
    }

    // Getters
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public boolean isIssued() { return isIssued; }
    public String getIssuedTo() { return issuedTo; }

    // Setters
    public void setIssued(boolean issued) { this.isIssued = issued; }
    public void setIssuedTo(String issuedTo) { this.issuedTo = issuedTo; }

    @Override
    public String toString() {
        String status = isIssued ? "Issued to: " + issuedTo : "Available";
        return "Title: " + title + " | Author: " + author + " | Genre: " + genre + " | Status: " + status;
    }
}
