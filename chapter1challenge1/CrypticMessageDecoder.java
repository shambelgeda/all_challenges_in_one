import java.util.Scanner;

public class CrypticMessageDecoder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Step 1: Take a single positive integer as input
        System.out.print("Enter the cryptic message (a positive integer): ");
        int number = input.nextInt();
        // Step 2: Extract digits using arithmetic operators only
        // Get last digit
        int lastDigit = number % 10;

        // Find total number of digits
        int numDigits = (int) Math.log10(number) + 1;

        // Get first digit
        int firstDigit = (int) (number / Math.pow(10, numDigits - 1));

        // Remove first and last digits to find middle digits
        int middlePart = number / 10;           // remove last digit
        int secondLastDigit = middlePart % 10;  // second-last digit
        int secondDigit = (number / (int) Math.pow(10, numDigits - 2)) % 10;

        // Step 3: Perform the required calculations
        int product = firstDigit * lastDigit;
        int sum = secondDigit + secondLastDigit;

        // Step 4: Concatenate as strings
        String finalCode = "" + product + sum;

        // Step 5: Display output
        System.out.println("The decrypted code is: " + finalCode);

        input.close();
    }
}
