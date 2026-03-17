package model;

public class Transaction {
    private String transactionId;
    private String accountId;
    private double amount;
    private String type;
    private String date;
    public Transaction(String transactionId,String accountId,double amount,String type,String date){
        this.transactionId = transactionId;
        this.accountId = accountId;
        this.amount = amount;
        this.type = type;
        this.date = date;
    }
    public String getTransactionId(){
        return  transactionId;
    }
    public String getAccountId(){
        return  accountId;
    }
    public double getAmount(){
        return  amount;
    }
    public String getType(){
        return  type;
    }
    public String getDate(){
        return  date;
    }
    public void setAmount(double amount){
        if(amount > 0){
            this.amount = amount;
        }else{
            System.out.println("Enter Correct Amount");
        }
    }
    public void setType(String type){
        this.type = type;
    }
    public  void setDate(String date){
        this.date = date;
    }
}
