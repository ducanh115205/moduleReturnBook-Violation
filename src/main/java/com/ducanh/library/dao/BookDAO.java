package com.ducanh.library.dao;

import com.ducanh.library.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BookDAO {
    public boolean updateBookStatus(String bookId, String bookStatus) {
        String sql = "UPDATE Book SET bookStatus = ? WHERE bookId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bookStatus);
            ps.setString(2, bookId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Cannot update book status", e);
        }
    }
}
