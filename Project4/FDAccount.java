public class FDAccount extends Account {

    private int noOfDays;
    private int ageOfACHolder;

    public FDAccount(double amount, int noOfDays, int ageOfACHolder) throws InvalidInputException {
        if (amount < 0) {
            throw new InvalidInputException("Invalid FD amount. Please enter non-negative values.");
        }
        if (noOfDays < 0) {
            throw new InvalidInputException("Invalid Number of days. Please enter non-negative values.");
        }
        if (ageOfACHolder < 0) {
            throw new InvalidInputException("Invalid age. Please enter non-negative values.");
        }
        this.amount = amount;
        this.noOfDays = noOfDays;
        this.ageOfACHolder = ageOfACHolder;
        this.interestRate = determineRate();
    }

    private double determineRate() {
        boolean senior = ageOfACHolder >= 60;
        boolean aboveCrore = amount > 10000000;

        if (aboveCrore) {
            if (noOfDays >= 7 && noOfDays <= 14) return 6.50;
            else if (noOfDays >= 15 && noOfDays <= 29) return 6.75;
            else if (noOfDays >= 30 && noOfDays <= 45) return 6.75;
            else if (noOfDays >= 45 && noOfDays <= 60) return 8.00;
            else if (noOfDays >= 61 && noOfDays <= 184) return 8.50;
            else if (noOfDays >= 185 && noOfDays <= 365) return 10.00;
            else return 0.0;
        } else {
            if (noOfDays >= 7 && noOfDays <= 14) return senior ? 5.00 : 4.50;
            else if (noOfDays >= 15 && noOfDays <= 29) return senior ? 5.25 : 4.75;
            else if (noOfDays >= 30 && noOfDays <= 45) return senior ? 6.00 : 5.50;
            else if (noOfDays >= 45 && noOfDays <= 60) return senior ? 7.50 : 7.00;
            else if (noOfDays >= 61 && noOfDays <= 184) return senior ? 8.00 : 7.50;
            else if (noOfDays >= 185 && noOfDays <= 365) return senior ? 8.50 : 8.00;
            else return 0.0;
        }
    }

    @Override
    public double calculateInterest() {
        return amount * interestRate / 100;
    }
}