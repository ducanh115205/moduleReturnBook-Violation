package com.ducanh.library;

import com.ducanh.library.view.SearchBorrowFrm;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SearchBorrowFrm().setVisible(true));
    }
}
