import java.util.Scanner;

public class BMI{
    public static void main(String[] args) {
        final double LOWEST_NORMAL = 18.5;
        final double OVERWEIGHT = 25.0;
        
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double weight = input.nextDouble();
        double heightCm = input.nextDouble();
        
        double heightM = heightCm / 100;
        double bmi = weight / (heightM * heightM);
        boolean normal = bmi >= LOWEST_NORMAL && bmi < OVERWEIGHT;
        
        System.out.println("Name: " + name);
        System.out.printf("Weight: %.2f kg%n", weight);
        System.out.printf("Height: %.2f m%n", heightM);
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.println("Normal BMI: " + normal);
        
        input.close();
    }
}