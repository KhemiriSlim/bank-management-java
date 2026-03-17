package model;

public class Account {
    private String accountId;
    private String customerId;
    private double balance;
    private String type;
    public Account(String accountId,String customerId,double balance,String type){
        this.accountId = accountId;
        this.customerId = customerId;
        this.balance = balance;
        this.type = type;
    }
    public String getAccountId(){
        return accountId;
    }
    public String getCustomerId(){
        return customerId;
    }
    public double getBalance(){
        return balance;
    }
    public String getType(){
        return type;
    }
    public void setType(String type){
        this.type = type;
    }
    public void setBalance(double balance){
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Enter correct Balance");
        }
    }
}
