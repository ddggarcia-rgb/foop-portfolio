import java.util.Scanner;

public class SamalTripBudget{
    public static void main(String[] args){
        final double BOAT_FARE = 30.00;
        final double ENTRANCE_FEE = 150.00;
        final double COTTAGE = 1500.00;
        final int TRIPS = 2;
        
        Scanner input = new Scanner(System.in);
        String leader = input.nextLine().trim();
        int people = input.nextInt();
        int travelMinutes = input.nextInt();
        double budget = input.nextDouble();
        
        double boatTotal = BOAT_FARE * TRIPS * people;
        double entranceTotal = ENTRANCE_FEE * people;
        double total = boatTotal + entranceTotal + COTTAGE;
        double perPerson = total / people;
        
        int hours = travelMinutes / 60;
        int minutes = travelMinutes % 60;
        boolean withinBudget = perPerson <= budget;
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.println("Leader: " + leader);
        System.out.println("Group Size: " + people);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", boatTotal);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", entranceTotal);
        System.out.printf("%-14s%12.2f%n", "Cottage", COTTAGE);
        System.out.printf("%-14s%12.2f%n", "Total", total);
        System.out.printf("%-14s%12.2f%n", "Per Person", perPerson);
        System.out.println("Travel Time: " + hours + " hr " + minutes + " min");
        System.out.println("Within Budget: " + withinBudget);
        
        input.close();
    }
}