import java.util.Scanner;
public class IncomeTaxCalculator {
	
		public static void main(String[] args) {
			
			// Scanner to get user input
			Scanner scan = new Scanner(System.in);
			
			// Prompts user to enter their weekly income
			System.out.print("Please enter your weekly income: $");
			// Declaring the user input to weeklyIncome as a double variable
			double weeklyIncome = scan.nextDouble();
			
			// Declaring taxRate as a double
			double taxRate;
			
			
			// if-else-if structure of income brackets to figure out weeklyIncome tax rate
			if (weeklyIncome < 500) {
				taxRate = 0.10;
			} else if (weeklyIncome < 1500) {
				taxRate = 0.15;
			} else if (weeklyIncome < 2500) {
				taxRate = 0.20;
			} else {
				taxRate = 0.30;
			}
		
			// Declaring taxWithheld as a double
			double taxWithheld;
			
			// Calculating the tax withholdings
			taxWithheld = weeklyIncome * taxRate;
		
			// Printing the results
			System.out.printf("Based off your weekly income your tax rate is: %.0f%%\n", taxRate * 100);
			System.out.printf("The amount withheld this week is $%.2f\n", taxWithheld);
			
			// closing the scanner
			scan.close();
		}
	}


