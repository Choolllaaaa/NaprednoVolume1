package Bank;


import java.util.ArrayList;

interface InterestBearingAccount{
    public void addInterest();
}


abstract class Account{

    String holder_name;
    int card_number;
    static double currentAmount;

    public Account(String holder_name, int card_number, double currentAmount){
        this.holder_name = holder_name;
        this.card_number = card_number;
        Account.currentAmount = currentAmount;
    }

    public double accountCheck(){
        return currentAmount;
    }

    public void addMoney(double money){
        currentAmount += money;
    }

    public void withdrawMoney(double money){
        currentAmount -= money;
    }

}

class InterestCheckingAccount extends Account implements InterestBearingAccount{
    public static double INTEREST_RATE = .03;

    public InterestCheckingAccount(String holder_name, int card_number, double currentAmount, double INTEREST_RATE) {
        super(holder_name, card_number, currentAmount);
        InterestCheckingAccount.INTEREST_RATE = INTEREST_RATE;
    }

    @Override
    public void addInterest() {
        double momentalna = currentAmount;
        double momentalna_procent = momentalna*INTEREST_RATE;
        currentAmount+=momentalna_procent;
    }
}

class PlatinumCheckingAccount extends InterestCheckingAccount{
    public PlatinumCheckingAccount(String holder_name, int card_number, double currentAmount) {
        super(holder_name, card_number, currentAmount, INTEREST_RATE*2);
    }

    @Override
    public void addInterest() {
        double momentalna = this.currentAmount;
        double momentalna_procent = momentalna*INTEREST_RATE;
        currentAmount+=momentalna_procent;
    }
}

class NonInterestCheckingAccount extends Account{
    public NonInterestCheckingAccount(String holder_name, int card_number, double currentAmount) {
        super(holder_name, card_number, currentAmount);
    }
}



public class Bank {

    ArrayList<Account> accounts = new ArrayList<>();
    int totalAccounts;

    public Bank(){

    }

    public int totalAssets(){
        int sum = 0;
        for (int i = 0; i < accounts.size(); i++) {
            double v = accounts.get(i).accountCheck();
            sum += (int) v;
        }
        return sum;
    }

    public void addInterest(){
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i) instanceof InterestBearingAccount){
                    InterestBearingAccount ac = (InterestBearingAccount) accounts.get(i);
                    ac.addInterest();
            }
        }
    }

}
