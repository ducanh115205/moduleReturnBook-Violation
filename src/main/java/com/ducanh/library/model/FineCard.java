package com.ducanh.library.model;

import java.time.LocalDate;

public class FineCard {
    private String fineId;
    private String transactionId;
    private double fineAmount;
    private LocalDate fineDate;
    private String reason;
    private String paymentStatus;

    private BorrowTransaction transaction;

    public FineCard() {}

    public FineCard(String fineId, String transactionId, double fineAmount,
                    LocalDate fineDate, String reason, String paymentStatus) {
        this.fineId = fineId;
        this.transactionId = transactionId;
        this.fineAmount = fineAmount;
        this.fineDate = fineDate;
        this.reason = reason;
        this.paymentStatus = paymentStatus;
    }

    public String getFineId() { return fineId; }
    public void setFineId(String fineId) { this.fineId = fineId; }
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public double getFineAmount() { return fineAmount; }
    public void setFineAmount(double fineAmount) { this.fineAmount = fineAmount; }
    public LocalDate getFineDate() { return fineDate; }
    public void setFineDate(LocalDate fineDate) { this.fineDate = fineDate; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public BorrowTransaction getTransaction() { return transaction; }
    public void setTransaction(BorrowTransaction transaction) { this.transaction = transaction; }
}
