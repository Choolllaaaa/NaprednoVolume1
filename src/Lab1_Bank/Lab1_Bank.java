package Lab1_Bank;
import java.util.*;

class Account{

    String name;
    double balance;
    long id;

    public Account(String name, double balance){
        this.name = name;
        this.balance = balance;

        Random random = new Random();
        id = random.nextLong();
    }

    public double getBalance() {
        return balance;
    }

    public String getName(){
        return name;
    }

    public long getId(){
        return id;
    }

    public void setBalance(double b){
        this.balance = b;
    }

    @Override
    public String toString() {
        return "Name: " + name + "\n" + "Balance: " + balance + "$ \n";
    }


}

abstract class Transaction {
    private final long fromId;
    private final long toId;
    private final String description;
    private final double amount;

    public Transaction(long fromId, long toId, String description, double amount){
        this.fromId = fromId;
        this.toId = toId;
        this.description = description;
        this.amount = amount;
    }

    public double getAmount(){
        return amount;
    }

    public long getFromId(){
        return fromId;
    }

    public long getToId(){
        return toId;
    }

}

class FlatAmountProvisionTransaction extends Transaction{
    long fromId;
    long toId;
    double amount;
    double flatProvision;

    public FlatAmountProvisionTransaction(long fromId, long toId,double amount, double flatProvision) {
        super(fromId, toId, "FlatAmount", amount);
        this.flatProvision = flatProvision; //fiksna provizija pri kakva bilo suma na transakcijata
    }

    public double getFlatAmount(){
        return amount;
    }

    @Override
    public boolean equals(Object o) {
        return this == o;
    }

    @Override
    public int hashCode() {
        return Objects.hash(fromId, toId, amount, flatProvision);
    }

}

class FlatPercentProvisionTransaction extends Transaction{
    long fromId;
    long toId;
    double amount;
    int centsPerDollar;

    public FlatPercentProvisionTransaction(long fromId, long toId, double amount, int centsPerDollar){
        super(fromId, toId,"FlatPercent" , amount);
        this.centsPerDollar = centsPerDollar; // procentualno zema na provizijata
    }

    public int getPercent() {
        return centsPerDollar;
    }

    @Override
    public boolean equals(Object o) {
        return this == o;
    }

    @Override
    public int hashCode() {
        return Objects.hash(fromId, toId, amount, centsPerDollar);
    }
}

public class Lab1_Bank {

    Account []accounts;
    String bank_name;
    static double total_transactions = 0;
    static double total_provision = 0;

    public Lab1_Bank(String bank_name, Account[] accounts){
        this.accounts = accounts;
        this.bank_name = bank_name;
    }

    public boolean makeTransaction(Transaction t){
        Account a = null;
        Account b = null;

        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i].id == t.getFromId()){
                a = accounts[i];
            }
            if (accounts[i].id == t.getToId()){
                b = accounts[i];
            }
            if (b!=null && a!=null){
                break;
            }
        }

        if ((a!=null && b!=null) && (a.balance >= t.getAmount())){
            if (t instanceof FlatPercentProvisionTransaction){
                double provision = 0;
                int centsperdollar = ((FlatPercentProvisionTransaction) t).centsPerDollar;
                double total = (t.getAmount() * centsperdollar) / 100;
                provision = total - t.getAmount();
                total_transactions += total;
                total_provision += provision;
                return true;
            }
            if (t instanceof FlatAmountProvisionTransaction){
                double provision = ((FlatAmountProvisionTransaction) t).flatProvision;
                double total = t.getAmount() + provision;
                total_transactions += total;
                total_provision += provision;
                return true;
            }
            else{
                return true;
            }
        }

        else{
            return false;
        }
    }

    public double totalTransfers(){
        return total_transactions;
    }

    public double totalProvision(){
        return total_provision;
    }

    @Override
    public String toString() {
        System.out.println("Name: " + bank_name);
        System.out.println();

        for (int i = 0; i < accounts.length; i++) {
            System.out.println("Name: " + accounts[i].name);
            System.out.println("Balance: " + accounts[i].getBalance() + "$");
        }

        System.out.println();

        System.out.println("Total provisions: " + total_provision + "$");
        System.out.println("Total transfers: " + total_transactions + "$");

        return null;
    }

}

