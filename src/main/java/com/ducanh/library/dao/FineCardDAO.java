package com.ducanh.library.dao;

import com.ducanh.library.model.FineCard;
import com.ducanh.library.util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class FineCardDAO {
    public boolean insertFineCard(FineCard fine) {
        String sql = "INSERT INTO FineCard (fineId, transactionId, fineAmount, fineDate, reason, paymentStatus) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, fine.getFineId());
            ps.setString(2, fine.getTransactionId());
            ps.setDouble(3, fine.getFineAmount());
            ps.setDate(4, Date.valueOf(fine.getFineDate()));
            ps.setString(5, fine.getReason());
            ps.setString(6, fine.getPaymentStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Cannot insert fine card", e);
        }
    }

    public boolean updatePaymentStatus(String fineId, String paymentStatus) {
        String sql = "UPDATE FineCard SET paymentStatus = ? WHERE fineId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, paymentStatus);
            ps.setString(2, fineId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Cannot update payment status", e);
        }
    }
}
