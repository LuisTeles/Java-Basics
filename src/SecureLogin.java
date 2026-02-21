import java.util.Scanner;

public class SecureLogin {
    // 1. Fixed the signature to include 'public' and 'String[] args'
    public static void main(String[] args) {
        String password = "Java123";
        int attempts = 0; // Starting at 0 as per instructions
        Scanner scanner = new Scanner(System.in);
        String passwordAttempt = "";

        do {
            System.out.println("Enter the password:");
            passwordAttempt = scanner.nextLine();
            attempts++; // Increment the counter immediately

            if (passwordAttempt.equals(password)) {
                System.out.println("Access Granted");
                break; // Exit loop immediately on success
            } else if (attempts >= 3) {
                System.out.println("Account Locked");
                // The loop condition (attempts < 3) will handle the exit
            } else {
                System.out.println("Try again. Attempts left: " + (3 - attempts));
            }

        } while (attempts < 3); // The loop stops naturally when attempts reach 3

        scanner.close(); // Good practice to close the scanner!
    }
}