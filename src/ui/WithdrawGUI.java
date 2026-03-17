package ui;

import model.Customer;
import service.AccountService;

import javax.swing.*;
import java.awt.*;

public class WithdrawGUI extends BaseGUI {
    private Customer customer;
    private AccountService accountService = new AccountService();

    public WithdrawGUI(Customer customer) {
        super("Withdraw");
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
        card.setPreferredSize(new Dimension(340, 300));

        JLabel title = createTitle("Withdraw");
        JLabel sub   = new JLabel("Remove money from your account", SwingConstants.CENTER);
        sub.setFont(new Font("Arial", Font.PLAIN, 13));
        sub.setForeground(TEXT_MUTED);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField amountField = createField("Enter amount");
        JButton withdrawBtn= createPrimaryButton("Withdraw");
        JButton backBtn= createBackButton();

        withdrawBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText().trim());
                boolean success = accountService.withdraw(customer.getId(), amount);
                if (success) {
                    JOptionPane.showMessageDialog(frame, "Withdraw successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    frame.dispose();
                    new DashboardGUI(customer).show();
                } else {
                    JOptionPane.showMessageDialog(frame, "Withdraw failed!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Enter a valid amount!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backBtn.addActionListener(e -> {
            frame.dispose();
            new DashboardGUI(customer).show();
        });

        card.add(title);
        card.add(Box.createVerticalStrut(6));
        card.add(sub);
        card.add(Box.createVerticalStrut(24));
        card.add(amountField);
        card.add(Box.createVerticalStrut(12));
        card.add(withdrawBtn);
        card.add(Box.createVerticalStrut(8));
        card.add(backBtn);

        frame.add(card);
        frame.setVisible(true);
    }
}