import java.util.Scanner;

public class Main {

  public static void main(String[] args) {
    System.out.print("Welcome to tip calculator and bill splitter!\n\n");
    // Create an InputReader object for user input
    Scanner inputReader = new Scanner(System.in);

    // Prompt user for the bill amount and store the value with validation
    double totalBill = 0;
    do {
      System.out.print("Enter the bill amount (positive number): ");
      while (!inputReader.hasNextDouble()) {
        System.out.println("Invalid input. Please enter a valid bill amount.");
        inputReader.next(); // Clear invalid input
      }
      totalBill = inputReader.nextDouble();
    } while (totalBill <= 0);

    // Prompt user for the tip percentage and store the value with validation
    double tipRate = 0;
    do {
      System.out.print("Enter the tip percentage (0-100): ");
      while (!inputReader.hasNextDouble()) {
        System.out.println("Invalid input. Please enter a valid tip percentage.");
        inputReader.next(); // Clear invalid input
      }
      tipRate = inputReader.nextDouble();
    } while (tipRate < 0 || tipRate > 100);

    // Calculate the tip amount
    double calculatedTip = totalBill * tipRate / 100;

    // Calculate the total bill including tip
    double grandTotal = totalBill + calculatedTip;
    System.out.println("Total amount (including tip): $" + grandTotal);

    // Ask user if they want to split the bill
    boolean shouldSplit = false;
    String splitChoice;
    do {
      System.out.print("Do you want to split the bill with friends? (yes/no): ");
      splitChoice = inputReader.next().toLowerCase();
      if (splitChoice.equals("yes")) {
        shouldSplit = true;
      } else if (splitChoice.equals("no")) {
        shouldSplit = false;
      } else {
        System.out.println("Invalid input. Please enter 'yes' or 'no'.");
      }
    } while (!splitChoice.equals("yes") && !splitChoice.equals("no"));

    // If the user chooses to split the bill, handle further input for splitting
    if (shouldSplit) {
      // Prompt user for the number of friends with validation
      int friendCount = -1;
      do {
        System.out.print("Enter the number of friends (excluding yourself): ");
        while (!inputReader.hasNextInt()) {
          System.out.println("Invalid input. Please enter a valid number of friends.");
          inputReader.next(); // Clear invalid input
        }
        friendCount = inputReader.nextInt();
      } while (friendCount < 0);

      // Prompt user to check if they want to include themselves in the split with validation
      boolean includeUser = false;
      String userChoice;
      do {
        System.out.print("Do you want to include yourself in the split? (yes/no): ");
        userChoice = inputReader.next().toLowerCase();
        if (userChoice.equals("yes")) {
          includeUser = true;
        } else if (userChoice.equals("no")) {
          includeUser = false;
        } else {
          System.out.println("Invalid input. Please enter 'yes' or 'no'.");
        }
      } while (!userChoice.equals("yes") && !userChoice.equals("no"));

      // Determine the total number of people to split the bill with
      int totalPeople = friendCount;
      if (includeUser) {
        totalPeople += 1; // Add 1 to include the user
      }

      // Check if totalPeople is greater than 0 to avoid division by zero
      if (totalPeople > 0) {
        // Calculate the amount each person has to pay
        double perPersonAmount = grandTotal / totalPeople;
        System.out.println("Each person pays: $" + perPersonAmount);
      } else {
        System.out.println("Error: The number of people cannot be zero.");
      }
    } else {
      // If no split, just show the total amount
      System.out.println("Total amount (including tip): $" + grandTotal);
    }

    // Close the scanner to prevent resource leaks
    inputReader.close();
  }
}
