package ui;

import model.Customer;
import service.AccountService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class TransactionGUI extends BaseGUI {
    private Customer customer;
    private AccountService accountService = new AccountService();

    public TransactionGUI(Customer customer) {
        super("Transaction History");
        this.customer = customer;
    }

    @Override
    public void show() {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                BorderFactory.createEmptyBorder(32, 32, 32, 32)
        ));
        card.setPreferredSize(new Dimension(500, 400));
        frame.setSize(560, 500);

        JLabel title = createTitle("Transaction History");
        JLabel sub   = new JLabel("All your past operations", SwingConstants.CENTER);
        sub.setFont(new Font("Arial", Font.PLAIN, 13));
        sub.setForeground(TEXT_MUTED);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        // table
        String[] columns = {"Type", "Amount", "Date"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        accountService.fillTransactionTable(customer.getId(), model);

        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER, 1));

        JButton backBtn = createBackButton();
        backBtn.addActionListener(e -> {
            frame.dispose();
            new DashboardGUI(customer).show();
        });

        card.add(title);
        card.add(Box.createVerticalStrut(6));
        card.add(sub);
        card.add(Box.createVerticalStrut(20));
        card.add(scrollPane);
        card.add(Box.createVerticalStrut(12));
        card.add(backBtn);

        frame.add(card);
        frame.setVisible(true);
    }
}