import java.util.Scanner;

public class LibraryCheck{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine().trim();
        char type = sc.next().charAt(0);
        int daysOverdue = sc.nextInt();
        
        double ratePerDay;
        if (type == 'R') {
            ratePerDay = 20.00;
        }
        else if (type == 'F'){
            ratePerDay = 10.00;
        }
        else {
            ratePerDay = 5.00;
        }
        
        double fine = daysOverdue * ratePerDay;
        
        System.out.println("Borrower: " + name);
        System.out.println("Days Overdue: " + daysOverdue);
        System.out.printf("Fine: P%.2f%n", fine);
        
        if (fine >= 100.00){
            System.out.println("Borrowing: Suspended");
        }
        else {
            System.out.println("Borrowing: Allowed");
        }
        
        sc.close();
    }
}