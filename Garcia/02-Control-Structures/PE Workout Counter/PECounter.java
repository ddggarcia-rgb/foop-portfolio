import java.util.Scanner;

public class PECounter{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String exercise = sc.nextLine().trim();
        int sets = sc.nextInt();
        int reps = sc.nextInt();
        
        System.out.println("Exercise: " + exercise);
        
        for (int set = 1; set <= sets; set++) {
            System.out.print("Set " + set + ":");
            for (int rep = 1; rep <= reps; rep++) {
                System.out.print(" " + rep);
            }
            System.out.println();
        }
        
        int totalReps = sets * reps;
        System.out.println("Total Reps: " + totalReps);
        
        sc.close();
    }
}