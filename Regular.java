public class Regular extends Account {
    private static final double INTEREST_RATE = 0.06;
    private static final double MAINTENANCE_FEE = 10.0;

    public Regular(int number, Customer customer, double balance){
        super(number, customer, balance);
    }

    @Override 
    public void applyMonthlyUpdate(){
        double interest = balance * INTEREST_RATE;
    //Instead of making two math processes, I condensed this down to one line for the balance.
        balance = balance + interest - MAINTENANCE_FEE;
    }

    @Override 
    public String toString(){
        return "Account Type: Regular\n"
            + super.toString()
            + "\nInterest Rate: " 
    //The interest needs to read as a percentage, so formatting the string this way will let the user see it in that percent format.
            + String.format("%.0f%%", INTEREST_RATE * 100)
            + "\nMaintenance fee: $"
            + String.format("%.2f", MAINTENANCE_FEE);
    }
    
}
