import java.util.Scanner;

public class HandsOnActivity{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int [] number = new int[5];
        for (int i = 0; i < 5; i++){
            number[i] = input.nextInt();
        }
        System.out.println("Your favorite numbers are:\n");
        for (int i = 0; i < 5; i++){
            System.out.println("Number " + (i + 1) + ": " + number[i]);
        }
    }
}