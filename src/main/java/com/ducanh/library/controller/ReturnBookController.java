package com.ducanh.library.controller;

import com.ducanh.library.dao.BookDAO;
import com.ducanh.library.dao.BorrowTransactionDAO;
import com.ducanh.library.dao.BorrowedBookDAO;
import com.ducanh.library.model.BorrowTransaction;
import com.ducanh.library.model.BorrowedBook;
import com.ducanh.library.model.FineCard;

import java.time.LocalDate;
import java.util.List;

public class ReturnBookController {
    private final BorrowTransactionDAO borrowTransactionDAO = new BorrowTransactionDAO();
    private final BorrowedBookDAO borrowedBookDAO = new BorrowedBookDAO();
    private final BookDAO bookDAO = new BookDAO();
    private final ViolationController violationController = new ViolationController();

    public List<BorrowTransaction> handleSearch(String clientId) {
        return borrowTransactionDAO.findByClientId(clientId);
    }

    public List<BorrowedBook> selectBorrowTransaction(String transactionId) {
        return borrowedBookDAO.getBorrowedBooksByTransactionId(transactionId);
    }

    public FineCard processReturn(BorrowTransaction trans, List<BorrowedBook> borrowedBooks, LocalDate returnDate) {
        if (isViolation(trans, borrowedBooks, returnDate)) {
            return violationController.calculateFine(trans, borrowedBooks, returnDate);
        }

        trans.setReturnDate(returnDate);
        trans.setTransactionStatus("Đã trả");
        borrowTransactionDAO.updateReturnDate(trans.getTransactionId(), returnDate);
        borrowTransactionDAO.updateTransactionStatus(trans.getTransactionId(), "Đã trả");

        for (BorrowedBook borrowedBook : borrowedBooks) {
            borrowedBook.setReturnCondition("Nguyên vẹn");
            borrowedBookDAO.updateReturnCondition(borrowedBook.getBorrowedBookId(), borrowedBook.getReturnCondition());
            bookDAO.updateBookStatus(borrowedBook.getBookId(), "Có sẵn");
        }
        return null;
    }

    public void handleCancel() {
    }

    private boolean isViolation(BorrowTransaction trans, List<BorrowedBook> borrowedBooks, LocalDate returnDate) {
        if (returnDate.isAfter(trans.getDueDate())) {
            return true;
        }
        for (BorrowedBook borrowedBook : borrowedBooks) {
            if (!"Nguyên vẹn".equalsIgnoreCase(borrowedBook.getReturnCondition())) {
                return true;
            }
        }
        return false;
    }
}
