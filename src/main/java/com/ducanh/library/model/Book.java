package com.ducanh.library.model;

public class Book {
    private String bookId;
    private String title;
    private String author;
    private String bookStatus;

    public Book() {}

    public Book(String bookId, String title, String author, String bookStatus) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.bookStatus = bookStatus;
    }

    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getBookStatus() { return bookStatus; }
    public void setBookStatus(String bookStatus) { this.bookStatus = bookStatus; }
}
