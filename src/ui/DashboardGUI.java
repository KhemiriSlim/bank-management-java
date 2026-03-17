package ui;

import model.Customer;
import service.AccountService;

import javax.swing.*;
import java.awt.*;

public class DashboardGUI extends BaseGUI {
    private Customer customer;
    private AccountService accountService = new AccountService();

    public DashboardGUI(Customer customer) {
        super("Dashboard");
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
        card.setPreferredSize(new Dimension(340, 450));

        // welcome
        JLabel welcome = createTitle("Welcome, " + customer.getName());
        JLabel email   = new JLabel(customer.getEmail(), SwingConstants.CENTER);
        email.setFont(new Font("Arial", Font.PLAIN, 13));
        email.setForeground(TEXT_MUTED);
        email.setAlignmentX(Component.CENTER_ALIGNMENT);

        // balance card
        JPanel balanceCard = new JPanel();
        balanceCard.setBackground(PRIMARY);
        balanceCard.setLayout(new BoxLayout(balanceCard, BoxLayout.Y_AXIS));
        balanceCard.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        balanceCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        JLabel balLabel = new JLabel("Total balance");
        balLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        balLabel.setForeground(new Color(180, 210, 240));
        balLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        double balance = accountService.checkBalance(customer.getId());
        JLabel balAmount = new JLabel(String.format("$%.2f", balance));
        balAmount.setFont(new Font("Arial", Font.BOLD, 26));
        balAmount.setForeground(WHITE);
        balAmount.setAlignmentX(Component.LEFT_ALIGNMENT);
        balanceCard.add(balLabel);
        balanceCard.add(balAmount);

        // buttons
        JButton depositBtn     = createPrimaryButton("Deposit");
        JButton withdrawBtn    = createPrimaryButton("Withdraw");
        JButton balanceBtn     = createPrimaryButton("Check Balance");
        JButton historyBtn     = createPrimaryButton("Transaction History");
        JButton logoutBtn      = createBackButton(); // ← reuse createBackButton
        logoutBtn.setText("Logout");

        // actions
        depositBtn.addActionListener(e -> {
            frame.dispose();
            new DepositGUI(customer).show();
        });

        withdrawBtn.addActionListener(e -> {
            frame.dispose();
            new WithdrawGUI(customer).show();
        });

        balanceBtn.addActionListener(e -> {
            frame.dispose();
            new BalanceGUI(customer).show();
        });

        historyBtn.addActionListener(e -> {
            frame.dispose();
            new TransactionGUI(customer).show();
        });

        logoutBtn.addActionListener(e -> {
            frame.dispose();
            new GUIMenu().show();
        });

        // assemble
        card.add(welcome);
        card.add(Box.createVerticalStrut(4));
        card.add(email);
        card.add(Box.createVerticalStrut(20));
        card.add(balanceCard);
        card.add(Box.createVerticalStrut(20));
        card.add(depositBtn);
        card.add(Box.createVerticalStrut(8));
        card.add(withdrawBtn);
        card.add(Box.createVerticalStrut(8));
        card.add(balanceBtn);
        card.add(Box.createVerticalStrut(8));
        card.add(historyBtn);
        card.add(Box.createVerticalStrut(8));
        card.add(logoutBtn);

        frame.add(card);
        frame.setVisible(true);
    }
}