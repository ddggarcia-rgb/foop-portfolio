import java.util.Scanner;

public class SavingsGoal{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String item = sc.nextLine().trim();
        double price = sc.nextDouble();
        double weeklySavings = sc.nextDouble();
        
        double totalSaved = 0;
        int weeks = 0;
        
        while (totalSaved < price) {
            weeks++;
            totalSaved += weeklySavings;
            System.out.printf("Week %d: P%.2f%n", weeks, totalSaved);
        }
        
        double extra = totalSaved - price;
        
        System.out.println("Item: " + item);
        System.out.println("Weeks Needed: " + weeks);
        System.out.printf("Extra Money: P%.2f%n", extra);
        
        sc.close();
    }
}