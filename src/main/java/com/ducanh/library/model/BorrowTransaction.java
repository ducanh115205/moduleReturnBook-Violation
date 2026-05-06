package com.ducanh.library.model;

import java.time.LocalDate;

public class BorrowTransaction {
    private String transactionId;
    private String clientId;
    private String staffId;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private String transactionStatus;

    public BorrowTransaction() {}

    public BorrowTransaction(String transactionId, String clientId, String staffId,
                             LocalDate borrowDate, LocalDate dueDate,
                             LocalDate returnDate, String transactionStatus) {
        this.transactionId = transactionId;
        this.clientId = clientId;
        this.staffId = staffId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.transactionStatus = transactionStatus;
    }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }
    public String getStaffId() { return staffId; }
    public void setStaffId(String staffId) { this.staffId = staffId; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public void setBorrowDate(LocalDate borrowDate) { this.borrowDate = borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public String getTransactionStatus() { return transactionStatus; }
    public void setTransactionStatus(String transactionStatus) { this.transactionStatus = transactionStatus; }
}
