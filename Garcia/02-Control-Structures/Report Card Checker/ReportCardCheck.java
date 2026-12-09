import java.util.Scanner;

public class ReportCardCheck{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine().trim();
        int q1 = sc.nextInt();
        int q2 = sc.nextInt();
        int q3 = sc.nextInt();
        int q4 = sc.nextInt();
        
        double average = (q1 + q2 + q3 + q4) / 4.0;
        
        String descriptor;
        if (average >= 90) {
            descriptor = "Outstanding";
        }
        else if (average >= 85) {
            descriptor = "Very Satisfactory";
        }
        else if (average >= 80) {
            descriptor = "Satisfactory";
        }
        else if (average >= 75) {
            descriptor = "Fairly Satisfactory";
        }
        else {
            descriptor = "Did Not Meet Expectations";
        }
        
        String remarks;
        if (average >= 75) {
            remarks = "Passed";
        }
        else {
            remarks = "Failed";
        }
        
        String honor;
        if (average >= 98) {
            honor = "With Highest Honors";
        }
        else if (average >= 95) {
            honor = "With High Honors";
        }
        else if (average >= 90) {
            honor = "With Honors";
        }
        else {
            honor = "None";
        }
        
        System.out.println("Name: " + name);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Descriptor: " + descriptor);
        System.out.println("Remarks: " + remarks);
        System.out.println("Honor: " + honor);
        
        sc.close();
    }
}