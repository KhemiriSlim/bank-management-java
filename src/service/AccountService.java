package service;

import oracle.jdbc.proxy.annotation.Pre;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;
public class AccountService {
    private Connection conn = DatabaseConnection.getInstance().getConnection();
    public boolean createAccount(String customerId,double balance,String type){
        String sql = "INSERT INTO accounts (account_id,customer_id,balance,type) VALUES (?,?,?,?)";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, UUID.randomUUID().toString());
            stmt.setString(2, customerId);
            stmt.setDouble(3, balance);
            stmt.setString(4, type);
            stmt.executeUpdate();
            System.out.println("Account created successfully!");
            return true;

        }catch (SQLException e){
            System.out.println("Creating Account failed: " + e.getMessage());
            return false;
        }
    }
    public boolean deposit(String customerId,Double amount){
        String sql = "Update accounts set balance = balance + ? where customer_id = ?";
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0!");
            return false;
        }
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setDouble(1, amount);
            stmt.setString(2, customerId);
            stmt.executeUpdate();
            System.out.println("Deposit successful!");
            saveTransaction(customerId,amount,"Deposit");
            return true;
        }catch (SQLException e){
            System.out.println("Deposit failed: " + e.getMessage());
            return false;
        }
    }
    public boolean withdraw(String customerId,Double amount){
        String sql = "Update accounts set balance = balance - ? where customer_id = ?";
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0!");
            return false;
        }
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setDouble(1, amount);
            stmt.setString(2, customerId);
            stmt.executeUpdate();
            System.out.println("Withdraw successful!");
            saveTransaction(customerId,amount,"Withdraw");
            return true;

        }catch (SQLException e){
            System.out.println("Withdraw failed: " + e.getMessage());
            return false;
        }
    }
    public double checkBalance(String customerId){
        String sql = "Select balance from accounts where customer_id = ?";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1,customerId);
            ResultSet res =  stmt.executeQuery();
            if(res.next()){
                double balance = res.getDouble("balance");
                System.out.println("Your balance: " + balance);
                return balance;
            }
            System.out.println("You Balance:");
        }catch (SQLException e){
            System.out.println("Account Not Found: " + e.getMessage());
        }
        return -1;
    }
    public String getAccountId(String customerId) {
        String sql = "SELECT account_id FROM accounts WHERE customer_id = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, customerId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String accountId = rs.getString("account_id");
                System.out.println("Found accountId: " + accountId); // ← add this
                return accountId;
            } else {
                System.out.println("No account found for customerId: " + customerId); // ← add this
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }
    public void fillTransactionTable(String customerId, javax.swing.table.DefaultTableModel model) {
        String sql = "SELECT t.amount, t.type, t.date_time " +
                "FROM transactions t, accounts a " +
                "WHERE t.account_id = a.account_id " +
                "AND a.customer_id = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, customerId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("type"),
                        String.format("$%.2f", rs.getDouble("amount")),
                        rs.getString("date_time")
                });
            }
        } catch (SQLException e) {
            System.out.println("Failed: " + e.getMessage());
        }
    }
    public boolean saveTransaction(String customerId, double amount, String type){
        String sql = "INSERT INTO transactions (transaction_id , account_id , amount , type , date_time) VALUES (? ,? ,? ,? ,?)";
        String accountId = getAccountId(customerId);
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1,UUID.randomUUID().toString());
            stmt.setString(2,accountId);
            stmt.setDouble(3,amount);
            stmt.setString(4,type);
            stmt.setString(5,java.time.LocalDateTime.now().toString());
            stmt.executeUpdate();
            return true;
        }catch (SQLException e){
            System.out.println("Transaction Not Found: " + e.getMessage());
            return false;
        }
    }
    public void getTransaction(String customerId){
        String sql = "SELECT t.amount, t.type, t.date_time " +
                "FROM transactions t " +
                "JOIN accounts a ON t.account_id = a.account_id " +
                "WHERE a.customer_id = ?";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1,customerId);
            ResultSet res = stmt.executeQuery();
            System.out.println("\n=== Transaction History ===");
            boolean hasTransactions = false;
            while(res.next()){
                hasTransactions = true;
                System.out.println(res.getString("type") + " | " +
                        res.getDouble("amount") + " | " +
                        res.getString("date_time"));
            }
            if (!hasTransactions) {
                System.out.println("No transactions yet!");
            }
        }catch (SQLException e){
            System.out.println("Failed: " + e.getMessage());
        }
    }
}
