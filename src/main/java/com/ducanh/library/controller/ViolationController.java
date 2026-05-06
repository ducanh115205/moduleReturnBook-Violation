package com.ducanh.library.controller;

import com.ducanh.library.dao.BookDAO;
import com.ducanh.library.dao.BorrowTransactionDAO;
import com.ducanh.library.dao.BorrowedBookDAO;
import com.ducanh.library.dao.FineCardDAO;
import com.ducanh.library.model.BorrowTransaction;
import com.ducanh.library.model.BorrowedBook;
import com.ducanh.library.model.FineCard;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

public class ViolationController {
    private static final double LATE_FINE_PER_DAY = 10000;
    private static final double DAMAGED_COVER_FINE = 20000;
    private static final double TORN_PAGE_FINE = 30000;
    private static final double LOST_BOOK_FINE = 100000;

    private final FineCardDAO fineCardDAO = new FineCardDAO();
    private final BorrowTransactionDAO borrowTransactionDAO = new BorrowTransactionDAO();
    private final BorrowedBookDAO borrowedBookDAO = new BorrowedBookDAO();
    private final BookDAO bookDAO = new BookDAO();

    public FineCard calculateFine(BorrowTransaction trans, List<BorrowedBook> borrowedBooks, LocalDate returnDate) {
        double amount = 0;
        StringBuilder reason = new StringBuilder();

        if (returnDate.isAfter(trans.getDueDate())) {
            long lateDays = ChronoUnit.DAYS.between(trans.getDueDate(), returnDate);
            amount += lateDays * LATE_FINE_PER_DAY;
            reason.append("Trả muộn ").append(lateDays).append(" ngày. ");
        }

        for (BorrowedBook borrowedBook : borrowedBooks) {
            String condition = borrowedBook.getReturnCondition();
            if ("Hỏng bìa".equalsIgnoreCase(condition)) {
                amount += DAMAGED_COVER_FINE;
                reason.append("Sách ").append(borrowedBook.getBookId()).append(" hỏng bìa. ");
            } else if ("Rách trang".equalsIgnoreCase(condition)) {
                amount += TORN_PAGE_FINE;
                reason.append("Sách ").append(borrowedBook.getBookId()).append(" rách trang. ");
            } else if ("Mất sách".equalsIgnoreCase(condition)) {
                amount += LOST_BOOK_FINE;
                reason.append("Sách ").append(borrowedBook.getBookId()).append(" bị mất. ");
            }
        }

        FineCard fine = new FineCard();
        fine.setFineId("F" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        fine.setTransactionId(trans.getTransactionId());
        fine.setFineAmount(amount);
        fine.setFineDate(LocalDate.now());
        fine.setReason(reason.toString().trim());
        fine.setPaymentStatus("Chưa thanh toán");
        fine.setTransaction(trans);
        return fine;
    }

    public boolean createFineCard(FineCard fine) {
        return fineCardDAO.insertFineCard(fine);
    }

    public boolean confirmPayment(FineCard fine, List<BorrowedBook> borrowedBooks, LocalDate returnDate) {
        fine.setPaymentStatus("Đã thanh toán");
        fineCardDAO.updatePaymentStatus(fine.getFineId(), fine.getPaymentStatus());

        BorrowTransaction trans = fine.getTransaction();
        trans.setReturnDate(returnDate);
        trans.setTransactionStatus("Đã trả");

        borrowTransactionDAO.updateReturnDate(trans.getTransactionId(), returnDate);
        borrowTransactionDAO.updateTransactionStatus(trans.getTransactionId(), "Đã trả");

        for (BorrowedBook borrowedBook : borrowedBooks) {
            borrowedBookDAO.updateReturnCondition(borrowedBook.getBorrowedBookId(), borrowedBook.getReturnCondition());

            String bookStatus = "Có sẵn";
            if ("Mất sách".equalsIgnoreCase(borrowedBook.getReturnCondition())) {
                bookStatus = "Mất";
            } else if ("Hỏng bìa".equalsIgnoreCase(borrowedBook.getReturnCondition())
                    || "Rách trang".equalsIgnoreCase(borrowedBook.getReturnCondition())) {
                bookStatus = "Ngừng lưu thông";
            }
            bookDAO.updateBookStatus(borrowedBook.getBookId(), bookStatus);
        }
        return true;
    }

    public void cancelViolation() {
    }
}
