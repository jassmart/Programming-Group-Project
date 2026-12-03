public class Checking extends Account {

    private int transactionCount;
    private static final int FREE_TRANSACTIONS = 2;
    private static final double TRANSACTION_FEE = 3.0;

    public Checking(int number, Customer customer, double balance) {
        super(number, customer, balance);
        this.transactionCount = 0;
    
    }

    //This override is going to let us use the deposit function from account, but add on the transaction counter that is required for checking
    @Override 
    public void deposit(double amount){
        super.deposit(amount);
    // if statement prevents a failed deposit being counted as a transaction
        if (amount > 0) {
           transactionCount++; 
        }
    }

    //This override is here to let us use the withdraw function and we have to make sure it only counts valid withdraws
    @Override 
    public double withdraw(double amount){
        double actualAmount = super.withdraw(amount);
    //This if is here to ensure we are only counting valid withdraws, if the actual amount in the bank is more than 0, the transaction counts
        if (actualAmount > 0) {
            transactionCount++;            
        }
        return actualAmount;
    }

    //Monthly updates will be tweaked to fit the specific account. No super needed since the original is abstract and we are making adjustments per account type
    @Override 
    public void applyMonthlyUpdate(){
         //This if statement is here to keep track of the extra transactions and charge the person appropriately for the transactions
        if (transactionCount > FREE_TRANSACTIONS) {

            int extraTransactions = transactionCount - FREE_TRANSACTIONS;

            double totalFee = extraTransactions * TRANSACTION_FEE;

            balance = balance - totalFee;
        }

        //Resetting the transaction count outside the if statement stops the code from only resetting if they owe a fee. It would never reset if the person only did one transaction.
        transactionCount = 0;
    }

    @Override 
    public String toString() {
        return "Account Type: Checking\n"
            + super.toString()
            + "\nMonthly Transactions: " + transactionCount;
    }
    

}
