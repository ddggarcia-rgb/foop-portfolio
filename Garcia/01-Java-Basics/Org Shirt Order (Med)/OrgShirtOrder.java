import java.util.Scanner;

public class OrgShirtOrder{
    public static void main(String[] args){
        final double PRICE = 285.00;
        final int PACK_SIZE = 5;
        
        Scanner sc = new Scanner(System.in);
        int shirts = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        String size = sc.nextLine();
        double paid = sc.nextDouble();
        
        char sizeLetter = size.charAt(0);
        int packs = shirts / PACK_SIZE;
        int loose = shirts % PACK_SIZE;
        double total = shirts * PRICE;
        double balance = total - paid;
        int percentPaid = (int) (paid / total * 100);
        boolean fullyPaid = paid >= total;
        
        System.out.println("Buyer: " + name);
        System.out.println("Size: " + sizeLetter);
        System.out.println("Shirts: " + shirts);
        System.out.println("Packs of " + PACK_SIZE + ": " + packs);
        System.out.println("Loose Shirts: " + loose);
        System.out.printf("Total Cost: P%.2f%n", total);
        System.out.printf("Amount Paid: P%.2f%n", paid);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.println("Percent Paid: " + percentPaid + "%");
        System.out.println("Fully Paid: " + fullyPaid);
        
        sc.close();
    }
}