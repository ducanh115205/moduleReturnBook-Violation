package com.ducanh.library.view;

import com.ducanh.library.controller.ViolationController;
import com.ducanh.library.model.BorrowedBook;
import com.ducanh.library.model.FineCard;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class ViolationFrm extends JFrame {
    private final JTextArea txtReason = new JTextArea(4, 30);
    private final JTextField txtFineAmount = new JTextField(12);
    private final JLabel lblPaymentStatus = new JLabel("Chưa thanh toán");

    private final JButton btnCreateFine = new JButton("Lập phiếu phạt");
    private final JButton btnConfirmPayment = new JButton("Xác nhận thanh toán");
    private final JButton btnCancel = new JButton("Hủy");

    private final FineCard fine;
    private final List<BorrowedBook> borrowedBooks;
    private final LocalDate returnDate;
    private final ViolationController controller = new ViolationController();
    private boolean createdFine = false;

    public ViolationFrm(FineCard fine, List<BorrowedBook> borrowedBooks, LocalDate returnDate) {
        this.fine = fine;
        this.borrowedBooks = borrowedBooks;
        this.returnDate = returnDate;

        setTitle("Xử lý vi phạm");
        setSize(620, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel lblTitle = new JLabel("XỬ LÝ VI PHẠM", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel infoPanel = new JPanel(new GridLayout(6, 2, 8, 8));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        infoPanel.add(new JLabel("Mã phiếu mượn:"));
        infoPanel.add(new JLabel(fine.getTransactionId()));

        infoPanel.add(new JLabel("Mã phiếu phạt:"));
        infoPanel.add(new JLabel(fine.getFineId()));

        infoPanel.add(new JLabel("Ngày phạt:"));
        infoPanel.add(new JLabel(String.valueOf(fine.getFineDate())));

        infoPanel.add(new JLabel("Lý do:"));
        txtReason.setText(fine.getReason());
        infoPanel.add(new JScrollPane(txtReason));

        infoPanel.add(new JLabel("Tổng tiền phạt:"));
        txtFineAmount.setText(String.valueOf(fine.getFineAmount()));
        infoPanel.add(txtFineAmount);

        infoPanel.add(new JLabel("Trạng thái thanh toán:"));
        infoPanel.add(lblPaymentStatus);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnCreateFine);
        buttonPanel.add(btnConfirmPayment);
        buttonPanel.add(btnCancel);

        add(lblTitle, BorderLayout.NORTH);
        add(infoPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        btnCreateFine.addActionListener(e -> actionPerformedCreateFine());
        btnConfirmPayment.addActionListener(e -> actionPerformedConfirmPayment());
        btnCancel.addActionListener(e -> {
            new SearchBorrowFrm().setVisible(true);
            dispose();
        });
    }

    private void actionPerformedCreateFine() {
        try {
            fine.setReason(txtReason.getText().trim());
            fine.setFineAmount(Double.parseDouble(txtFineAmount.getText().trim()));
            boolean ok = controller.createFineCard(fine);
            if (ok) {
                createdFine = true;
                lblPaymentStatus.setText("Chưa thanh toán");
                JOptionPane.showMessageDialog(this, "Lập phiếu phạt thành công");
            }
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
        }
    }

    private void actionPerformedConfirmPayment() {
        if (!createdFine) {
            JOptionPane.showMessageDialog(this, "Vui lòng lập phiếu phạt trước khi xác nhận thanh toán");
            return;
        }

        try {
            boolean ok = controller.confirmPayment(fine, borrowedBooks, returnDate);
            if (ok) {
                lblPaymentStatus.setText("Đã thanh toán");
                JOptionPane.showMessageDialog(this, "Trả sách và xử lý vi phạm thành công");
                new SearchBorrowFrm().setVisible(true);
                dispose();
            }
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
        }
    }
}
