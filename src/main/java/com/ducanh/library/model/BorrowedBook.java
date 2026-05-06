package com.ducanh.library.model;

public class BorrowedBook {
    private String borrowedBookId;
    private String transactionId;
    private String bookId;
    private String returnCondition;

    // Các thuộc tính này chỉ để hiển thị dữ liệu join từ bảng Book lên JTable.
    private String bookTitle;
    private String author;
    private String bookStatus;

    public BorrowedBook() {}

    public BorrowedBook(String borrowedBookId, String transactionId, String bookId, String returnCondition) {
        this.borrowedBookId = borrowedBookId;
        this.transactionId = transactionId;
        this.bookId = bookId;
        this.returnCondition = returnCondition;
    }

    public String getBorrowedBookId() { return borrowedBookId; }
    public void setBorrowedBookId(String borrowedBookId) { this.borrowedBookId = borrowedBookId; }
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }
    public String getReturnCondition() { return returnCondition; }
    public void setReturnCondition(String returnCondition) { this.returnCondition = returnCondition; }
    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getBookStatus() { return bookStatus; }
    public void setBookStatus(String bookStatus) { this.bookStatus = bookStatus; }
}
