public class Gold extends Account {

    private static final double INTEREST_RATE = 0.05;

    public Gold(int number, Customer customer, double balance){
         super(number, customer, balance);
    }

    @Override 
        public double withdraw(double amount){
    //The if statement prevents invalid withdrawl amounts.
            if (amount <= 0) {
                System.out.println("Invalid withdraw amount.");
                return 0.0;            
            } else {
    //Gold accounts need to be able to have unlimited withdrawls.
                balance = balance - amount;
                return amount;
            }
   
    }

    @Override 
        public void applyMonthlyUpdate(){
    //I have this set up so that the debt of the consumer is able to accumulate interest because realistically, you are charged interest to a bank/credit card if you owe.
            double interest = balance * INTEREST_RATE;
            balance = balance + interest;
    }

    @Override 
        public String toString(){
            return "Account Type: Gold\n"
            + super.toString()
            + "\nInterest Rate: " 
    //The interest needs to read as a percentage, so formatting the string this way will let the user see it in that percent format.
            + String.format("%.0f%%", INTEREST_RATE * 100);
    }
}
