
public class Lottery {
    public static void main(String[] args) {
        // Step 1: Initialize array with winning numbers
        String[] winningNumbers = {
                "12-34-56-78-90",
                "33-44-11-66-22",
                "01-02-03-04-05"
        };

        double highestAverage = 0;
        String bestNumber = "";

        // Step 2: Loop through each number
        for (String number : winningNumbers) {
            System.out.println("Analyzing: " + number);

            // Remove dashes
            String noDashes = number.replace("-", "");

            // Convert to array of integers
            char[] digits = noDashes.toCharArray();
            int[] intDigits = new int[digits.length];
            int sum = 0;

            // Using for loop
            for (int i = 0; i < digits.length; i++) {
                intDigits[i] = Character.getNumericValue(digits[i]);
                sum += intDigits[i];
            }

            // Calculate average
            double average = (double) sum / intDigits.length;

            // Print analysis
            System.out.println("Digit Sum: " + sum + ", Digit Average: " + average);

            // Track highest average
            if (average > highestAverage) {
                highestAverage = average;
                bestNumber = number;
            }
        }

        // Step 3: Print the winner
        System.out.println("The winning number with the highest average is: "
                + bestNumber + " with an average of " + highestAverage);
    }
}

