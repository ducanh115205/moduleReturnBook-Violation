package com.ducanh.library.dao;

import com.ducanh.library.model.BorrowedBook;
import com.ducanh.library.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BorrowedBookDAO {
    public List<BorrowedBook> getBorrowedBooksByTransactionId(String transactionId) {
        List<BorrowedBook> list = new ArrayList<>();
        String sql = "SELECT bb.borrowedBookId, bb.transactionId, bb.bookId, bb.returnCondition, " +
                "b.title, b.author, b.bookStatus " +
                "FROM BorrowedBook bb JOIN Book b ON bb.bookId = b.bookId " +
                "WHERE bb.transactionId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, transactionId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    BorrowedBook borrowedBook = new BorrowedBook(
                            rs.getString("borrowedBookId"),
                            rs.getString("transactionId"),
                            rs.getString("bookId"),
                            rs.getString("returnCondition")
                    );
                    borrowedBook.setBookTitle(rs.getString("title"));
                    borrowedBook.setAuthor(rs.getString("author"));
                    borrowedBook.setBookStatus(rs.getString("bookStatus"));
                    list.add(borrowedBook);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Cannot get borrowed books", e);
        }
        return list;
    }

    public boolean updateReturnCondition(String borrowedBookId, String returnCondition) {
        String sql = "UPDATE BorrowedBook SET returnCondition = ? WHERE borrowedBookId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, returnCondition);
            ps.setString(2, borrowedBookId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Cannot update return condition", e);
        }
    }
}
