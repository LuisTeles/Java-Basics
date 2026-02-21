import java.util.Scanner;

/**
   PROBLEM 1: ATM SIMULATOR
   * GOAL: Create a program that simulates a bank teller machine.
   * CONCEPTS TO USE:
   1. 'while' loop: To keep the program running until the user chooses to "Exit".
   2. 'switch' or 'if-else': To handle different menu options (Check Balance, Deposit, Withdraw).
   3. 'if-else' (nested): To check if the user has enough money before a withdrawal.
   * INSTRUCTIONS:
   - Initialize a double variable 'balance' with a value of 1000.0.
   - Create a boolean variable 'isRunning' set to true.
   - Inside a 'while(isRunning)' loop:
   a. Print a menu: 1. View Balance, 2. Deposit, 3. Withdraw, 4. Exit.
   b. Capture user input (use Scanner class).
   c. If choice is 1: Print the current balance.
   d. If choice is 2: Ask for amount, add it to balance.
   e. If choice is 3: Ask for amount. IF amount <= balance, subtract it.
   ELSE, print "Insufficient funds".
   f. If choice is 4: Set 'isRunning' to false and stop the loop.
   g. Use an 'else' block to handle invalid menu choices (e.g., if user types 9).
 */

public class ATMSimulator {
    static void main() {
        double balance = 1000.0;
        boolean isRunning = true;
        int cashFlow = 0;

        // initialize Scanner
        Scanner options = new Scanner(System.in);

        /*
            1 - print current balance
            2 - add to balance
            3 - subtract from balance
            4 - exit
        */

        while (isRunning){
            System.out.println("1. View Balance, 2. Deposit, 3. Withdraw, 4. Exit.");
            cashFlow = options.nextInt();
            System.out.println(" ");
            switch (cashFlow) {
                case 1:
                    System.out.println("Current balance: "+ balance);
                    break;

                case 2:
                    System.out.println("Select a amount to add to balance");
                    balance += options.nextInt();
                    break;

                case 3:
                    System.out.println("Select a amount to remove from balance");
                    int withdraw = options.nextInt();

                    if (balance >= withdraw){
                        balance -= withdraw;
                    } else {
                        System.out.println("Insufficient Funds");
                    }
                    break;

                case 4:
                    System.out.println("Exit");
                    isRunning = false;
                    break;

                default:
                    System.out.println("Option does not exist try again");
                    break;
            }

        }
        options.close(); // Good practice to close the scanner!
    }
}
