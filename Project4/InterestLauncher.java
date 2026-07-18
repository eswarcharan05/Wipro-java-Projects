import java.util.Scanner;

public class InterestLauncher {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (choice != 4) {

            System.out.println("MAIN MENU");
            System.out.println("---------");
            System.out.println("1. Interest Calculator – SB");
            System.out.println("2. Interest Calculator – FD");
            System.out.println("3. Interest Calculator – RD");
            System.out.println("4. Exit");
            System.out.print("Enter your option (1..4): ");

            choice = Integer.parseInt(scanner.nextLine().trim());

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter the Average amount in your account: ");
                        double sbAmount = Double.parseDouble(scanner.nextLine().trim());
                        SBAccount sb = new SBAccount(sbAmount);
                        System.out.println("Interest gained: Rs. " + sb.calculateInterest());
                        break;

                    case 2:
                        System.out.print("Enter the FD amount: ");
                        double fdAmount = Double.parseDouble(scanner.nextLine().trim());
                        System.out.print("Enter the number of days: ");
                        int noOfDays = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Enter your age: ");
                        int fdAge = Integer.parseInt(scanner.nextLine().trim());
                        FDAccount fd = new FDAccount(fdAmount, noOfDays, fdAge);
                        System.out.println("Interest gained is: Rs. " + fd.calculateInterest());
                        break;

                    case 3:
                        System.out.print("Enter the monthly installment amount: ");
                        double monthlyAmount = Double.parseDouble(scanner.nextLine().trim());
                        System.out.print("Enter the number of months (6/9/12/15/18/21): ");
                        int noOfMonths = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Enter your age: ");
                        int rdAge = Integer.parseInt(scanner.nextLine().trim());
                        RDAccount rd = new RDAccount(monthlyAmount, noOfMonths, rdAge);
                        System.out.println("Interest gained is: Rs. " + rd.calculateInterest());
                        break;

                    case 4:
                        System.out.println("Exiting... Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 4.");
                }
            } catch (InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }

        scanner.close();
    }
}