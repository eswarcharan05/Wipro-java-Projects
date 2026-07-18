public class SBAccount extends Account {

    public SBAccount(double amount) throws InvalidInputException {
        if (amount < 0) {
            throw new InvalidInputException("Invalid amount. Please enter non-negative values.");
        }
        this.amount = amount;
        this.interestRate = 4.0; // Normal SB account rate
    }

    @Override
    public double calculateInterest() {
        return amount * interestRate / 100;
    }
}