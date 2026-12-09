import java.util.Scanner;

public class StepTracker {
    public static void main(String[] args) {
        final int GOAL = 10000;
        Scanner input = new Scanner(System.in);
        int days = input.nextInt();
        int total = 0;
        int goalDays = 0;
        int day = 1;
        while (day <= days) {
            int steps = input.nextInt();
            System.out.println("Day " + day + ": " + steps + " steps");
            total += steps;
            if (steps >= GOAL) {
                goalDays++;
            }
            day++;
        }
        
        double average = (double) total / days;
        System.out.println("Total steps: " + total);
        System.out.printf("Average steps: %.2f%n", average);
        System.out.println("Days Goal Reached: " + goalDays);
        input.close();
    }
}    