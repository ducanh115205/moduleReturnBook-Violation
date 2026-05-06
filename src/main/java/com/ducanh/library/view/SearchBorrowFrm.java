package com.ducanh.library.view;

import com.ducanh.library.controller.ReturnBookController;
import com.ducanh.library.model.BorrowTransaction;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SearchBorrowFrm extends JFrame {
    private final JTextField txtClientId = new JTextField(20);
    private final JButton btnSearch = new JButton("Tìm kiếm");
    private final JButton btnCancel = new JButton("Hủy");
    private final ReturnBookController controller = new ReturnBookController();

    public SearchBorrowFrm() {
        setTitle("Tìm kiếm phiếu mượn");
        setSize(420, 180);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblTitle = new JLabel("TÌM KIẾM PHIẾU MƯỢN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("Mã khách hàng:"));
        txtClientId.setText("");
        inputPanel.add(txtClientId);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnCancel);

        add(lblTitle, BorderLayout.NORTH);
        add(inputPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        btnSearch.addActionListener(e -> actionPerformedSearch());
        btnCancel.addActionListener(e -> dispose());
    }

    private void actionPerformedSearch() {
        String clientId = txtClientId.getText().trim();
        if (clientId.isEmpty()) {
            showMessage("Vui lòng nhập mã khách hàng");
            return;
        }

        try {
            List<BorrowTransaction> list = controller.handleSearch(clientId);
            if (list.isEmpty()) {
                showMessage("Khách hàng hiện không có sách cần trả hoặc mã khách hàng không tồn tại");
                return;
            }

            new BorrowTransactionListFrm(list).setVisible(true);
            dispose();
        } catch (RuntimeException ex) {
            showMessage("Lỗi: " + ex.getMessage());
        }
    }

    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}
