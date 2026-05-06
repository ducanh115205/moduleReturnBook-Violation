package com.ducanh.library.dao;

import com.ducanh.library.model.BorrowTransaction;
import com.ducanh.library.util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BorrowTransactionDAO {
    public BorrowTransaction findByTransactionId(String transactionId) {
        String sql = "SELECT * FROM BorrowTransaction WHERE transactionId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, transactionId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapBorrowTransaction(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Cannot find borrow transaction by ID", e);
        }
        return null;
    }

    public List<BorrowTransaction> findByClientId(String clientId) {
        List<BorrowTransaction> list = new ArrayList<>();
        String sql = "SELECT * FROM BorrowTransaction WHERE clientId = ? AND transactionStatus = N'Đang mượn'";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, clientId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapBorrowTransaction(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Cannot find borrow transactions by clientId", e);
        }
        return list;
    }

    public boolean updateTransactionStatus(String transactionId, String transactionStatus) {
        String sql = "UPDATE BorrowTransaction SET transactionStatus = ? WHERE transactionId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, transactionStatus);
            ps.setString(2, transactionId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Cannot update transaction status", e);
        }
    }

    public boolean updateReturnDate(String transactionId, java.time.LocalDate returnDate) {
        String sql = "UPDATE BorrowTransaction SET returnDate = ? WHERE transactionId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(returnDate));
            ps.setString(2, transactionId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Cannot update return date", e);
        }
    }

    private BorrowTransaction mapBorrowTransaction(ResultSet rs) throws SQLException {
        Date returnSqlDate = rs.getDate("returnDate");
        return new BorrowTransaction(
                rs.getString("transactionId"),
                rs.getString("clientId"),
                rs.getString("staffId"),
                rs.getDate("borrowDate").toLocalDate(),
                rs.getDate("dueDate").toLocalDate(),
                returnSqlDate == null ? null : returnSqlDate.toLocalDate(),
                rs.getString("transactionStatus")
        );
    }
}
