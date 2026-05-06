package com.ducanh.library.view;

import com.ducanh.library.controller.ReturnBookController;
import com.ducanh.library.model.BorrowTransaction;
import com.ducanh.library.model.BorrowedBook;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BorrowTransactionListFrm extends JFrame {
    private final JTable tblTransactions = new JTable();
    private final JButton btnSelect = new JButton("Chọn phiếu mượn");
    private final JButton btnBack = new JButton("Quay lại");
    private final List<BorrowTransaction> transactions;
    private final ReturnBookController controller = new ReturnBookController();

    public BorrowTransactionListFrm(List<BorrowTransaction> transactions) {
        this.transactions = transactions;

        setTitle("Danh sách phiếu mượn");
        setSize(720, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel lblTitle = new JLabel("DANH SÁCH PHIẾU MƯỢN ĐANG MỞ", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));

        displayList(transactions);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnSelect);
        buttonPanel.add(btnBack);

        add(lblTitle, BorderLayout.NORTH);
        add(new JScrollPane(tblTransactions), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        btnSelect.addActionListener(e -> actionPerformedSelect());
        btnBack.addActionListener(e -> {
            new SearchBorrowFrm().setVisible(true);
            dispose();
        });
    }

    public void displayList(List<BorrowTransaction> list) {
        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"Mã phiếu", "Mã khách hàng", "Mã nhân viên", "Ngày mượn", "Hạn trả", "Trạng thái"}, 0
        );
        for (BorrowTransaction t : list) {
            model.addRow(new Object[]{
                    t.getTransactionId(),
                    t.getClientId(),
                    t.getStaffId(),
                    t.getBorrowDate(),
                    t.getDueDate(),
                    t.getTransactionStatus()
            });
        }
        tblTransactions.setModel(model);
        tblTransactions.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void actionPerformedSelect() {
        int row = tblTransactions.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một phiếu mượn");
            return;
        }

        BorrowTransaction selected = transactions.get(row);
        List<BorrowedBook> books = controller.selectBorrowTransaction(selected.getTransactionId());
        new ReturnBookFrm(selected, books).setVisible(true);
        dispose();
    }
}
