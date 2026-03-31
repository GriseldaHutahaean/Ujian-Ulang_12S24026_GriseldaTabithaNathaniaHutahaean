package fintech.model;

import java.util.zip.DataFormatException;

public class Transaction {
    private static int idCounter = 0;
    private int id;
    private Account account;
    private double amount;
    private String postedAt;
    private String description;

    public Transaction(Account Account, double amount, String postedAt, String note){
        this.id = ++idCounter;
        this.account = Account;
        this.amount = amount;
        this.postedAt = postedAt;
        this.note = note;
        account.addTransaction(amount);
    }

    public int getid(){
        return id;
    }

    public Account getAccount(){
        return account;
    }

    public double getamount(){
        return amount;
    }

    public String getpostedAt(){
        return postedAt;
    }

    public String getdescription(){
        return description;
    }

    @Override
    public String toString(){
        return id + "|" + account.getAccountName() + "|" + amount + "|" + postedAt + "|" + description;
    }
}