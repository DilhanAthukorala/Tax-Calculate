import java.util.*;

class TaxCalculater {

    private static final Scanner input = new Scanner(System.in);

    public final static void clearConsole() {
        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) {
            e.printStackTrace(); // Handle any exceptions.
        }
    }

    // -------------------------------------WITHHOLDING TAX----------------------------------------
    public static void withholdingTax() {
        while (true) {
            clearConsole();

            System.out.println("--------------------------------------------------------------");
            System.out.println("|                       WITHHOLDING TAX                      |");
            System.out.println("--------------------------------------------------------------");
            System.out.println();
            System.out.println("     [1]  Rent Tax");
            System.out.println("     [2]  Bank Interest Tax");
            System.out.println("     [3]  Dividend Tax");
            System.out.println("     [4]  Back");
            System.out.println();
            System.out.print("Enter an option to continue > ");
            int option = input.nextInt();

            // choosing a option
            switch (option) {
                case 1:
                    rentTax();
                    break;
                case 2:
                    bankInterestTax();
                    break;
                case 3:
                    dividendTax();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Wrong input option.  Try again");
                    slowPrograme();
                    break;
            }
        }
    }

    // calculating rent tax
    public static void rentTax() {
        clearConsole();

        System.out.println("--------------------------------------------------------------");
        System.out.println("|                          RENT TAX                          |");
        System.out.println("--------------------------------------------------------------");
        System.out.println();
        System.out.print("Enter your rent : ");

        double rent = input.nextDouble();

        if (rent < 0) {
            System.out.println("Invalid input. Try again.");
        } else if (rent <= 100000) {
            System.out.println("You don’t have to pay Rent Tax.");
        } else {
            double tax = (rent - 100000) * 0.1;
            System.out.printf("You have to pay Rent Tax : %.2f%n", tax);
        }

        if (!calculateAgain()) {
            return;
        }
    }

    // calculating Bank Interest Tax
    public static void bankInterestTax() {
        while (true) {
            clearConsole();

            System.out.println("--------------------------------------------------------------");
            System.out.println("|                   BANK INTEREST TAX                        |");
            System.out.println("--------------------------------------------------------------");
            System.out.println();
            System.out.print("Enter your bank interest per year : ");

            double interest = input.nextDouble();

            if (interest < 0) {
                System.out.println("Invalid input. Try again.");
            } else {
                double tax = interest * 0.05;
                System.out.printf("You have to pay Bank Interest Tax per year : %.2f%n", tax);
            }

            if (!calculateAgain()) {
                break;
            }
        }
    }

    // calculating Dividend Tax
    public static void dividendTax() {
        while (true) {
            clearConsole();

            System.out.println("--------------------------------------------------------------");
            System.out.println("|                       DIVIDEND TAX                         |");
            System.out.println("--------------------------------------------------------------");
            System.out.println();
            System.out.print("Enter your total dividend per year : ");

            double dividend = input.nextDouble();

            if (dividend < 0) {
                System.out.println("Invalid input. Try again.");
            } else if (dividend <= 100000) {
                System.out.println("You don’t have to pay Dividend Tax.");
            } else {
                double tax = (dividend - 100000) * 0.1;
                System.out.printf("You have to pay Dividend Tax : %.2f%n", tax);
            }

            if (!calculateAgain()) {
                break;
            }
        }
    }

    // --------------------------------------PAYABLE TAX-------------------------------------
    public static void payableTax() {
        while (true) {
            clearConsole();

            System.out.println("--------------------------------------------------------------");
            System.out.println("|                       PAYABLE TAX                          |");
            System.out.println("--------------------------------------------------------------");
            System.out.println();
            System.out.print("Enter your employee payment per month : ");

            double payment = input.nextDouble();

            if (payment < 0) {
                System.out.println("Invalid input. Try again.");
            } else if (payment <= 100000) {
                System.out.println("You don't have to pay payable tax for this month.");
            } else if (payment <= 141667) {
                double tax = (payment - 100000) * 0.06;
                System.out.printf("Payable Tax : %.2f%n", tax);
            } else if (payment <= 183333) {
                double tax = (payment - 141667) * 0.12 + (41667 * 0.06);
                System.out.printf("Payable Tax : %.2f%n", tax);
            } else if (payment <= 225000) {
                double tax = (payment - 183333) * 0.18 + (41667 * 0.12) + (41667 * 0.06);
                System.out.printf("Payable Tax : %.2f%n", tax);
            } else if (payment <= 266667) {
                double tax = (payment - 225000) * 0.24 + (41667 * 0.18) + (41667 * 0.12) + (41667 * 0.06);
                System.out.printf("Payable Tax : %.2f%n", tax);
            } else if (payment <= 308333) {
                double tax = (payment - 266667) * 0.30 + (41667 * 0.24) + (41667 * 0.18)
                        + (41667 * 0.12) + (41667 * 0.06);
                System.out.printf("Payable Tax : %.2f%n", tax);
            } else {
                double tax = (payment - 308333) * 0.36 + (41667 * 0.30) + (41667 * 0.24)
                        + (41667 * 0.18) + (41667 * 0.12) + (41667 * 0.06);
                System.out.printf("Payable Tax : %.2f%n", tax);
            }

            if (!calculateAgain()) {
                return;
            }
        }
    }

    // -----------------------------------INCOME TAX-------------------------------------------
    public static void incomeTax() {
        while (true) {
            clearConsole();

            System.out.println("--------------------------------------------------------------");
            System.out.println("|                       INCOME TAX                          |");
            System.out.println("--------------------------------------------------------------");
            System.out.println();
            System.out.print("Enter your total income per year : ");

            double income = input.nextDouble();

            if (income < 0) {
                System.out.println("Invalid input. Try again.");
            } else if (income <= 1200000) {
                System.out.println("You don't have to pay Income Tax.");
            } else if (income <= 1700000) {
                double tax = (income - 1200000) * 0.06;
                System.out.printf("Income Tax : %.2f%n", tax);
            } else if (income <= 2200000) {
                double tax = (income - 1700000) * 0.12 + (500000 * 0.06);
                System.out.printf("Income Tax : %.2f%n", tax);
            } else if (income <= 2700000) {
                double tax = (income - 2200000) * 0.18 + (500000 * 0.12) + (500000 * 0.06);
                System.out.printf("Income Tax : %.2f%n", tax);
            } else if (income <= 3200000) {
                double tax = (income - 2700000) * 0.24 + (500000 * 0.18) + (500000 * 0.12) + (500000 * 0.06);
                System.out.printf("Income Tax : %.2f%n", tax);
            } else if (income <= 3700000) {
                double tax = (income - 3200000) * 0.30 + (500000 * 0.24) + (500000 * 0.18)
                        + (500000 * 0.12) + (500000 * 0.06);
                System.out.printf("Income Tax : %.2f%n", tax);
            } else {
                double tax = (income - 3700000) * 0.36 + (500000 * 0.30) + (500000 * 0.24)
                        + (500000 * 0.18) + (500000 * 0.12) + (500000 * 0.06);
                System.out.printf("Income Tax : %.2f%n", tax);
            }

            if (!calculateAgain()) {
                break;
            }
        }
    }

    // -------------------SOCIAL SECURITY CONTRIBUTION LEVY( SSCL) TAX---------------------------
    // Calculating Social Security Contribution Levy(SSCL)
    public static void socialSecurityContributionLevy() {
        while (true) {
            clearConsole();

            System.out.println("--------------------------------------------------------------");
            System.out.println("|        SOCIAL SECURITY CONTRIBUTION LEVY( SSCL) TAX        |");
            System.out.println("--------------------------------------------------------------");
            System.out.println();
            System.out.print("Enter value of good or service : ");

            double value = input.nextDouble();

            if (value < 0) {
                System.out.println("Invalid input. Try again.");
            } else {
                double saleTax = value * 0.025;
                double vat = (value + saleTax) * 0.25;
                double ssclTax = saleTax + vat;
                System.out.printf("You have to pay SSCL tax : %.2f%n", ssclTax);
            }

            if (!calculateAgain()) {
                break;
            }
        }
    }

    // ------------------------------------LEASING PAYMENT--------------------------------------
    // Calculating Leasing Payment
    public static void leasingPayment() {
        while (true) {
            clearConsole();

            System.out.println("--------------------------------------------------------------");
            System.out.println("|                        LEASING PAYMENT                     |");
            System.out.println("--------------------------------------------------------------");
            System.out.println();
            System.out.println("     [1]  Calculating monthly installment");
            System.out.println("     [2]  Searching leasing category");
            System.out.println("     [3]  Find leasing amount");
            System.out.println("     [4]  Back");
            System.out.println();
            System.out.print("Enter an option to continue > ");
            int option = input.nextInt();

            switch (option) {
                case 1:
                    calculatingMonthlyInstallment();
                    break;
                case 2:
                    searchingLeasingCategory();
                    break;
                case 3:
                    findLeasingAmount();
                    break;
                case 4: {
                    return;
                }
                default:
                    System.out.println("Wrong input option.Try again");
                    slowPrograme();
                    break;
            }
        }
    }

    // Calculating monthly installment
    public static void calculatingMonthlyInstallment() {
        while (true) {
            clearConsole();

            System.out.println("--------------------------------------------------------------");
            System.out.println("|             CALCULATING MONTHLY INSTALLMENT                |");
            System.out.println("--------------------------------------------------------------");
            System.out.println();

            double leaseAmount = checkPositive("Enter lease amount : ");
            double annualInterest = checkPositive("Enter annual interest rate : ");
            int year = checkYear();

            double monthlyInstallment = (leaseAmount * ((annualInterest / 100.0) / 12.0))
                    / (1 - 1 / Math.pow(1 + ((annualInterest / 100.0) / 12.0), year * 12));

            System.out.printf("Your monthly installment is : %.2f%n", monthlyInstallment);

            System.out.println();

            if (!calculateAgain()) {
                break;
            }
        }
    }

    // Find the Leasing Amount
    public static void searchingLeasingCategory() {
        while (true) {
            clearConsole();

            System.out.println("--------------------------------------------------------------");
            System.out.println("|                 FIND THE LEASING AMOUNT                    |");
            System.out.println("--------------------------------------------------------------");
            System.out.println();

            double monthlyInstallment = checkPositive("Enter the monthly lease payment amount you can pay : ");
            double annualInterest = checkPositive("Enter annual interest rate : ");
            int year = checkYear();

            double leaseAmount = (monthlyInstallment
                    * (1 - 1 / Math.pow((1 + ((annualInterest / 100.0) / 12.0)), year * 12)))
                    / ((annualInterest / 100.0) / 12.0);

            System.out.printf("You can get lease amount : %.2f%n", leaseAmount);

            System.out.println();

            if (!calculateAgain()) {
                break;
            }
        }
    }

    // Find leasing amount
    public static void findLeasingAmount() {
        while (true) {
            clearConsole();

            System.out.println("--------------------------------------------------------------");
            System.out.println("|                 SEARCH LEASING CATEGORY                    |");
            System.out.println("--------------------------------------------------------------");
            System.out.println();

            double leaseAmount = checkPositive("Enter lease amount : ");
            double annualInterest = checkPositive("Enter annual interest rate : ");

            System.out.println();
            for (int i = 3; i <= 5; i++) {
                double monthlyInstallment = (leaseAmount * ((annualInterest / 100.0) / 12.0))
                        / (1 - 1 / Math.pow(1 + ((annualInterest / 100.0) / 12.0), i * 12));
                System.out.printf("Your monthly installment for " + i + " year leasing plan : %.2f%n",
                        monthlyInstallment);
            }

            System.out.println();

            if (!calculateAgain()) {
                break;
            }
        }
    }

    // ----------------------------Common methods-----------------------------
    private static boolean calculateAgain() {
        System.out.println();
        System.out.print("Do you want to calculate again (Y/N) : ");
        char ch = input.next().charAt(0);
        return Character.toLowerCase(ch) == 'y';
    }

    private static double checkPositive(String prompt) {
        double value;
        do {
            System.out.print(prompt);
            value = input.nextDouble();
            if (value <= 0) {
                System.out.println("invalid value..Enter correct value again");
                System.out.println();
            }
        } while (value <= 0);

        return value;
    }

    private static int checkYear() {
        int year;
        do {
            System.out.print("Enter number of year : ");
            year = input.nextInt();
            if (year < 1 || year > 5) {
                System.out.println("invalid year..Enter correct value again");
                System.out.println();
            }
        } while (year < 1 || year > 5);

        return year;
    }

    private static void slowPrograme() {
        try {
            Thread.sleep(2000); // pause for 2 seconds (2000 ms)
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        while (true) {
            clearConsole();

            // creating main screen
            System.out.println("--------------------------------------------------------------");
            System.out.println("|             WELCOME TO TAX CALCULATOR SYSTEM               |");
            System.out.println("--------------------------------------------------------------");
            System.out.println();
            System.out.println("     [1]  Withholding Tax");
            System.out.println("     [2]  Payable Tax");
            System.out.println("     [3]  Income Tax");
            System.out.println("     [4]  Social Security Contribution Levy(SSCL)");
            System.out.println("     [5]  Leasing Payment");
            System.out.println("     [6]  Exit");
            System.out.println();
            System.out.print("Enter an option to continue > ");
            int option = input.nextInt();

            // choosing a option
            switch (option) {
                case 1:
                    withholdingTax();
                    break;
                case 2:
                    payableTax();
                    break;
                case 3:
                    incomeTax();
                    break;
                case 4:
                    socialSecurityContributionLevy();
                    break;
                case 5:
                    leasingPayment();
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Wrong input option.Try again");
                    slowPrograme();
                    break;
            }
        }
    }
}