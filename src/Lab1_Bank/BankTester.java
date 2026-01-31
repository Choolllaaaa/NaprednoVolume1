//class Account {
//    String name;
//    double balance;
//    long id;
//
//    public Account(String name, double balance) {
//        this.name = name;
//        this.balance = balance;
//        Random random = new Random();
//        id = random.nextLong();
//    }
//
//    public double getBalance() {
//        return balance;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public long getId() {
//        return id;
//    }
//
//    public void setBalance(double b) {
//        this.balance = b;
//    }
//
//    @Override
//    public String toString() {
//        return "Name: " + name + "\nBalance: " + String.format("%.2f", balance) + "$\n";
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//        Account account = (Account) o;
//        return id == account.id;
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(id);
//    }
//}
//
//class Bank {
//    Account[] accounts;
//    String bank_name;
//    double total_transactions = 0;
//    double total_provision = 0;
//
//    public Bank(String bank_name, Account[] accounts) {
//        // Make a copy of the accounts array
//        this.accounts = new Account[accounts.length];
//        for (int i = 0; i < accounts.length; i++) {
//            this.accounts[i] = accounts[i];
//        }
//        this.bank_name = bank_name;
//    }
//
//    public boolean makeTransaction(Transaction t) {
//        Account sender = null;
//        Account receiver = null;
//
//        // Find both accounts
//        for (int i = 0; i < accounts.length; i++) {
//            if (accounts[i].id == t.getFromId()) {
//                sender = accounts[i];
//            }
//            if (accounts[i].id == t.getToId()) {
//                receiver = accounts[i];
//            }
//            if (sender != null && receiver != null) {
//                break;
//            }
//        }
//
//        // Check if both accounts exist
//        if (sender == null || receiver == null) {
//            return false;
//        }
//
//        double provision = 0;
//        double totalToDeduct = 0;
//
//        // Calculate provision based on transaction type
//        if (t instanceof FlatPercentProvisionTransaction) {
//            int percent = ((FlatPercentProvisionTransaction) t).getPercent();
//            provision = (t.getAmount() * percent) / 100.0;
//            totalToDeduct = t.getAmount() + provision;
//        } else if (t instanceof FlatAmountProvisionTransaction) {
//            provision = ((FlatAmountProvisionTransaction) t).flatProvision;
//            totalToDeduct = t.getAmount() + provision;
//        } else {
//            totalToDeduct = t.getAmount();
//        }
//
//        // Check if sender has enough balance
//        if (sender.getBalance() < totalToDeduct) {
//            return false;
//        }
//
//        // Execute transaction
//        sender.setBalance(sender.getBalance() - totalToDeduct);
//        receiver.setBalance(receiver.getBalance() + t.getAmount());
//
//        // Update totals
//        total_transactions += t.getAmount();
//        total_provision += provision;
//
//        return true;
//    }
//
//    public double totalTransfers() {
//        return total_transactions;
//    }
//
//    public double totalProvision() {
//        return total_provision;
//    }
//
//    @Override
//    public String toString() {
//        StringBuilder sb = new StringBuilder();
//        sb.append("Name: ").append(bank_name).append("\n\n");
//
//        for (Account account : accounts) {
//            sb.append("Name: ").append(account.getName()).append("\n");
//            sb.append("Balance: ").append(String.format("%.2f", account.getBalance())).append("$\n");
//        }
//
//        return sb.toString();
//    }
//
//    public Account[] getAccounts() {
//        return accounts;
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//        Bank bank = (Bank) o;
//
//        if (!bank_name.equals(bank.bank_name)) return false;
//        if (accounts.length != bank.accounts.length) return false;
//
//        // Compare accounts (order matters based on test)
//        for (int i = 0; i < accounts.length; i++) {
//            if (!accounts[i].equals(bank.accounts[i])) {
//                return false;
//            }
//        }
//        return true;
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(bank_name, Arrays.hashCode(accounts));
//    }
//}