package com.ducanh.library.view;

import com.ducanh.library.controller.ReturnBookController;
import com.ducanh.library.model.BorrowTransaction;
import com.ducanh.library.model.BorrowedBook;
import com.ducanh.library.model.FineCard;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ReturnBookFrm extends JFrame {
    private final JTextField txtReturnDate = new JTextField(12);
    private final JTable tblBooks = new JTable();
    private final JButton btnSave = new JButton("Lưu kết quả");
    private final JButton btnCancel = new JButton("Hủy");

    private final BorrowTransaction trans;
    private final List<BorrowedBook> borrowedBooks;
    private final ReturnBookController controller = new ReturnBookController();

    public ReturnBookFrm(BorrowTransaction trans, List<BorrowedBook> borrowedBooks) {
        this.trans = trans;
        this.borrowedBooks = borrowedBooks;

        setTitle("Xác nhận trả sách");
        setSize(850, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel lblTitle = new JLabel("XÁC NHẬN TRẢ SÁCH", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel infoPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        infoPanel.add(new JLabel("Mã phiếu: " + trans.getTransactionId()));
        infoPanel.add(new JLabel("Mã khách hàng: " + trans.getClientId()));
        infoPanel.add(new JLabel("Ngày mượn: " + trans.getBorrowDate()));
        infoPanel.add(new JLabel("Hạn trả: " + trans.getDueDate()));
        infoPanel.add(new JLabel("Ngày trả thực tế yyyy-mm-dd:"));
        txtReturnDate.setText(LocalDate.now().toString());
        infoPanel.add(txtReturnDate);

        displayBooks();

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(lblTitle, BorderLayout.NORTH);
        topPanel.add(infoPanel, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(tblBooks), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        btnSave.addActionListener(e -> actionPerformedSave());
        btnCancel.addActionListener(e -> {
            new SearchBorrowFrm().setVisible(true);
            dispose();
        });
    }

    private void displayBooks() {
        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"Mã chi tiết", "Mã sách", "Tên sách", "Tác giả", "Tình trạng khi trả"}, 0
        );
        for (BorrowedBook b : borrowedBooks) {
            model.addRow(new Object[]{
                    b.getBorrowedBookId(),
                    b.getBookId(),
                    b.getBookTitle(),
                    b.getAuthor(),
                    "Nguyên vẹn"
            });
        }
        tblBooks.setModel(model);

        JComboBox<String> combo = new JComboBox<>(new String[]{
                "Nguyên vẹn", "Hỏng bìa", "Rách trang", "Mất sách"
        });
        TableColumn conditionColumn = tblBooks.getColumnModel().getColumn(4);
        conditionColumn.setCellEditor(new DefaultCellEditor(combo));
    }

    private void actionPerformedSave() {
        try {
            if (tblBooks.isEditing()) {
                tblBooks.getCellEditor().stopCellEditing();
            }

            LocalDate returnDate = LocalDate.parse(txtReturnDate.getText().trim());
            
            if (returnDate.isBefore(trans.getBorrowDate())) {
                JOptionPane.showMessageDialog(this, "Ngày trả thực tế không được nhỏ hơn ngày mượn");
                return;
            }
            
            for (int i = 0; i < borrowedBooks.size(); i++) {
                String condition = String.valueOf(tblBooks.getValueAt(i, 4));
                borrowedBooks.get(i).setReturnCondition(condition);
            }

            FineCard fine = controller.processReturn(trans, borrowedBooks, returnDate);
            if (fine == null) {
                JOptionPane.showMessageDialog(this, "Trả sách thành công");
                new SearchBorrowFrm().setVisible(true);
                dispose();
            } else {
                new ViolationFrm(fine, borrowedBooks, returnDate).setVisible(true);
                dispose();
            }
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Ngày trả phải có định dạng yyyy-mm-dd");
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
        }
    }
}
