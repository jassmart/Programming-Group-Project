public abstract class Account {
    private int accountNumber;
    protected double balance;
    private Customer customer;

    public Account(int number, Customer customer, double balance) {
        this.accountNumber = number;
        this.customer = customer;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public Customer getCustomer() {
        return customer;
    }
        
    public void deposit(double amount) {
        //This if statements prevents the user from entering a negative value, which would result in a withdrawl.
        if (amount > 0) {
            balance = balance + amount;
        } else {
            System.out.println(" Invalid deposit amount. ");
        }
    }

      public double withdraw(double amount) {
        //This if statements prevents the user entering a value that would technically be depositing money to the account
        if (amount <= 0)  {
            System.out.println(" Invalid withdrawl amount. ");
            return 0.0;
        }
        //This if statement returns a withdrawl amount of 0 if thhere are no funds in the account.
        if (balance <= 0) {
            return 0.0;
        }

        double actualAmount;
        //This if statement is saying if the amount is more than the balance, the actual amount they will receive is what the balance is. It will not overdraft here. We will add that function in the Gold account
        if (amount > balance) {
            actualAmount = balance;
        } else {
            actualAmount = amount;
        }

        balance = balance - actualAmount;
        return actualAmount;
    }
    //this is abstract because each subclass is going to specify the requirements for their monthly updates
    public abstract void applyMonthlyUpdate();

    @Override 
    public String toString() {
        return "Account Number: " + accountNumber
            + "\nCustomer: " + customer.getName()
            + "\nBalance: $" + String.format("%.2f", balance);
    }

}
