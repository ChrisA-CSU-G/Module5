import java.util.Scanner;

public class WeeklyTemperature {
    public static void main(String[] args) {

        String[] weekList = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        int[] tempList = {74, 80, 86, 90, 82, 70, 54};

        for (int i = 0; i < weekList.length; i++) {
            int number = i + 1;
            System.out.println(number + ". " + weekList[i]);
        }

        Scanner input = new Scanner(System.in);
        String userPrompt = "";

        while (!userPrompt.equalsIgnoreCase("exit")) {
            System.out.println("\nThis app displays average temperatures.");
            System.out.println("For a daily average, select the number corresponding to the day of the week you'd like to see.");
            System.out.println("For weekly average, enter 'week'.");
            System.out.print("To exit, type 'exit': ");
            userPrompt = input.nextLine();

            if (userPrompt.equals("1") || userPrompt.equals("2") || userPrompt.equals("3") ||
                userPrompt.equals("4") || userPrompt.equals("5") || userPrompt.equals("6") ||
                userPrompt.equals("7")) {

                int itemNumber = Integer.parseInt(userPrompt) - 1;
                System.out.println(weekList[itemNumber] + ": " + tempList[itemNumber]);
            }
            else if (userPrompt.equalsIgnoreCase("week")) {
                int total = 0;
                for (int i = 0; i < weekList.length; i++) {
                    System.out.println(weekList[i] + ": " + tempList[i]);
                    total += tempList[i];
                }
                double average = (double) total / tempList.length;
                System.out.println("Average Temperature: " + average);
            }
            else if (userPrompt.equalsIgnoreCase("exit")) {
                System.out.println("Exiting program...");
            }
            else {
                System.out.println("Input not recognized, please try again.");
            }
        }

        input.close();
    }
}