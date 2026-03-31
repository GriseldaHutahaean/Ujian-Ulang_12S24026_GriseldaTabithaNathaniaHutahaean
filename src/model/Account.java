package smartwallet.model;

public class Account{
    private String username;
    private String name;
    private String type;
    private double balance;

    public Account(String username, String name, String type){
        this.username = username;
        this.name = name;
        this.type = type;
        this.balance = 0.0;
    }

    String getusername(){
        return username;
    }

    String getname(){
        return name;
    }

    String gettype(){
        return type;
    }

    double getbalance(){
        return balance;
    }

    @Override
    public String toString(){
        return username + "|" + name + "|" + type + "|" + balance;
    }

}