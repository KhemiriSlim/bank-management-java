package ui;

import model.Customer;
import service.AccountService;

import javax.swing.*;
import java.awt.*;

public class BalanceGUI extends BaseGUI {
    private Customer customer;
    private AccountService accountService = new AccountService();

    public BalanceGUI(Customer customer) {
        super("Check Balance");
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
        card.setPreferredSize(new Dimension(340, 280));

        JLabel title = createTitle("Check Balance");
        JLabel sub   = new JLabel("Your current account balance", SwingConstants.CENTER);
        sub.setFont(new Font("Arial", Font.PLAIN, 13));
        sub.setForeground(TEXT_MUTED);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        // balance display card
        JPanel balanceCard = new JPanel();
        balanceCard.setBackground(PRIMARY);
        balanceCard.setLayout(new BoxLayout(balanceCard, BoxLayout.Y_AXIS));
        balanceCard.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        balanceCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 90));

        JLabel balLabel = new JLabel("Available balance");
        balLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        balLabel.setForeground(new Color(180, 210, 240));
        balLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        double balance = accountService.checkBalance(customer.getId());
        JLabel balAmount = new JLabel(String.format("$%.2f", balance));
        balAmount.setFont(new Font("Arial", Font.BOLD, 30));
        balAmount.setForeground(WHITE);
        balAmount.setAlignmentX(Component.LEFT_ALIGNMENT);

        balanceCard.add(balLabel);
        balanceCard.add(Box.createVerticalStrut(6));
        balanceCard.add(balAmount);

        // back button
        JButton backBtn = createBackButton();
        backBtn.addActionListener(e -> {
            frame.dispose();
            new DashboardGUI(customer).show();
        });

        card.add(title);
        card.add(Box.createVerticalStrut(6));
        card.add(sub);
        card.add(Box.createVerticalStrut(24));
        card.add(balanceCard);
        card.add(Box.createVerticalStrut(20));
        card.add(backBtn);

        frame.add(card);
        frame.setVisible(true);
    }
}