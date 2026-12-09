import java.util.Scanner;

public class CanteenOrder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);;
        int mealType = input.nextInt();
        input.nextLine();
        int quantity = input.nextInt();
        
        double price;
        String meal;
        switch (mealType) {
    case 1:
        meal = "Chicken Adobo with Rice";
        price = 65.00;
        System.out.printf("Meal: %s%nPrice: P%.2f%nQuantity: %d%n", meal, price, quantity);
        break;
    case 2:
        meal = "Pork Sinigang with Rice";
        price = 75.00;
        System.out.printf("Meal: %s%nPrice: P%.2f%nQuantity: %d%n", meal, price, quantity);
        break;
    case 3:
        meal = "Pancit Canton";
        price = 45.00;
        System.out.printf("Meal: %s%nPrice: P%.2f%nQuantity: %d%n", meal, price, quantity);
        break;
    case 4:
        meal = "Tortang Talong with Rice";
        price = 55.00;
        System.out.printf("Meal: %s%nPrice P%.2f%nQuantity: %d%n", meal, price, quantity);
        break;
    default:
        price = 0;
        }
        double total = (double) (price * quantity);
        if (price != 0) {
            System.out.printf("Total P%.2f%n", total);
        } else {
            System.out.println("Invalid meal Number");
        }
    }
}