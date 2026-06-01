package module1;

import java.util.ArrayList;
import java.util.Scanner;

public class Temperature {

    public static void main(String[] args) {

        // Create ArrayLists
        ArrayList<String> days = new ArrayList<>();
        ArrayList<Double> temperatures = new ArrayList<>();

        // Add days of the week
        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");
        days.add("Sunday");

        // Add temperatures
        temperatures.add(72.5);
        temperatures.add(74.0);
        temperatures.add(70.8);
        temperatures.add(69.5);
        temperatures.add(75.2);
        temperatures.add(78.1);
        temperatures.add(73.6);

        // Scanner for user input
        Scanner input = new Scanner(System.in);

        // Prompt user
        System.out.println("Enter a day of the week (Monday-Sunday)");
        System.out.println("or type 'week' to display all temperatures:");
        String userInput = input.nextLine();

        // Check if user entered "week"
        if (userInput.equalsIgnoreCase("week")) {

            double total = 0;

            System.out.println("\nWeekly Temperatures:");

            for (int i = 0; i < days.size(); i++) {
                System.out.println(days.get(i) + ": " + temperatures.get(i) + "°F");
                total += temperatures.get(i);
            }

            double average = total / temperatures.size();

            System.out.printf("\nWeekly Average Temperature: %.2f°F%n", average);

        } else {

            boolean found = false;

            for (int i = 0; i < days.size(); i++) {

                if (userInput.equalsIgnoreCase(days.get(i))) {

                    System.out.println(days.get(i) + ": " +
                            temperatures.get(i) + "°F");

                    found = true;
                }
            }

            if (!found) {
                System.out.println("Invalid day entered.");
            }
        }

        input.close();
    }
}