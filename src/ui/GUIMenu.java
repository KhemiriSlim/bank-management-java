package ui;

import model.Customer;
import service.BankService;
import service.AccountService;

import javax.swing.*;
import java.awt.*;

public class GUIMenu extends BaseGUI {
    private BankService bankService       = new BankService();
    private AccountService accountService = new AccountService();

    public GUIMenu() {
        super("Bank Management");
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
        card.setPreferredSize(new Dimension(340, 500));

        // title
        JLabel title = createTitle("Bank Management");
        JLabel sub   = new JLabel("Manage your account securely", SwingConstants.CENTER);
        sub.setFont(new Font("Arial", Font.PLAIN, 13));
        sub.setForeground(TEXT_MUTED);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        // tabs
        JPanel tabs      = new JPanel(new GridLayout(1, 2));
        JButton loginTab = new JButton("Login");
        JButton regTab   = new JButton("Register");
        styleTab(loginTab, true);
        styleTab(regTab, false);
        tabs.add(loginTab);
        tabs.add(regTab);
        tabs.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        tabs.setBackground(WHITE);

        // login panel
        JPanel loginPanel     = new JPanel();
        loginPanel.setLayout(new BoxLayout(loginPanel, BoxLayout.Y_AXIS));
        loginPanel.setBackground(WHITE);
        JTextField loginEmail = createField("Email");
        JPasswordField loginPass = new JPasswordField();
        loginPass.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        loginPass.setFont(new Font("Arial", Font.PLAIN, 14));
        loginPass.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                BorderFactory.createEmptyBorder(0, 12, 0, 12)
        ));
        JButton loginBtn = createPrimaryButton("Sign in");
        loginPanel.add(loginEmail);
        loginPanel.add(Box.createVerticalStrut(12));
        loginPanel.add(loginPass);
        loginPanel.add(Box.createVerticalStrut(20));
        loginPanel.add(loginBtn);

        // register panel
        JPanel regPanel      = new JPanel();
        regPanel.setLayout(new BoxLayout(regPanel, BoxLayout.Y_AXIS));
        regPanel.setBackground(WHITE);
        JTextField regName   = createField("Full name");
        JTextField regEmail  = createField("Email");
        JPasswordField regPass = new JPasswordField();
        regPass.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        regPass.setFont(new Font("Arial", Font.PLAIN, 14));
        regPass.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                BorderFactory.createEmptyBorder(0, 12, 0, 12)
        ));
        String[] types    = {"savings", "checking"};
        JComboBox<String> typeBox = new JComboBox<>(types);
        typeBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        typeBox.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton regBtn = createPrimaryButton("Create account");
        regPanel.add(regName);
        regPanel.add(Box.createVerticalStrut(12));
        regPanel.add(regEmail);
        regPanel.add(Box.createVerticalStrut(12));
        regPanel.add(regPass);
        regPanel.add(Box.createVerticalStrut(12));
        regPanel.add(typeBox);
        regPanel.add(Box.createVerticalStrut(20));
        regPanel.add(regBtn);
        regPanel.setVisible(false); // ← hidden by default

        // tab switching
        loginTab.addActionListener(e -> {
            loginPanel.setVisible(true);
            regPanel.setVisible(false);
            styleTab(loginTab, true);
            styleTab(regTab, false);
        });

        regTab.addActionListener(e -> {
            loginPanel.setVisible(false);
            regPanel.setVisible(true);
            styleTab(loginTab, false);
            styleTab(regTab, true);
        });

        // login action
        loginBtn.addActionListener(e -> {
            String email    = loginEmail.getText().trim();
            String password = new String(loginPass.getPassword()).trim();
            Customer customer = bankService.login(email, password);
            if (customer != null) {
                frame.dispose();
                new DashboardGUI(customer).show();
            } else {
                JOptionPane.showMessageDialog(frame, "Wrong email or password!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // register action
        regBtn.addActionListener(e -> {
            String name     = regName.getText().trim();
            String email    = regEmail.getText().trim();
            String password = new String(regPass.getPassword()).trim();
            String type     = (String) typeBox.getSelectedItem();

            boolean success = bankService.register(name, email, password);
            if (success) {
                Customer customer = bankService.login(email, password);
                accountService.createAccount(customer.getId(), 0.0, type);
                frame.dispose();
                new DashboardGUI(customer).show();
            } else {
                JOptionPane.showMessageDialog(frame, "Registration failed!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // assemble card
        card.add(title);
        card.add(Box.createVerticalStrut(6));
        card.add(sub);
        card.add(Box.createVerticalStrut(20));
        card.add(tabs);
        card.add(Box.createVerticalStrut(20));
        card.add(loginPanel);
        card.add(regPanel);

        frame.add(card);
        frame.setVisible(true);
    }

    private void styleTab(JButton btn, boolean active) {
        btn.setFont(new Font("Arial", Font.PLAIN, 13));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        if (active) {
            btn.setBackground(new Color(230, 241, 251));
            btn.setForeground(PRIMARY);
        } else {
            btn.setBackground(WHITE);
            btn.setForeground(TEXT_MUTED);
        }
    }
}