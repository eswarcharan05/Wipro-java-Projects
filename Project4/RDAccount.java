public class RDAccount extends Account {

    private int noOfMonths;
    private double monthlyAmount;

    public RDAccount(double monthlyAmount, int noOfMonths, int ageOfACHolder) throws InvalidInputException {
        if (monthlyAmount < 0) {
            throw new InvalidInputException("Invalid monthly amount. Please enter non-negative values.");
        }
        if (noOfMonths < 0) {
            throw new InvalidInputException("Invalid number of months. Please enter non-negative values.");
        }
        if (ageOfACHolder < 0) {
            throw new InvalidInputException("Invalid age. Please enter non-negative values.");
        }
        this.monthlyAmount = monthlyAmount;
        this.noOfMonths = noOfMonths;
        this.amount = monthlyAmount * noOfMonths;
        this.interestRate = determineRate(ageOfACHolder);
    }

    private double determineRate(int age) {
        boolean senior = age >= 60;
        switch (noOfMonths) {
            case 6: return senior ? 8.00 : 7.50;
            case 9: return senior ? 8.25 : 7.75;
            case 12: return senior ? 8.50 : 8.00;
            case 15: return senior ? 8.75 : 8.25;
            case 18: return senior ? 9.00 : 8.50;
            case 21: return senior ? 9.25 : 8.75;
            default: return 0.0;
        }
    }

    @Override
    public double calculateInterest() {
        return amount * interestRate / 100;
    }
}