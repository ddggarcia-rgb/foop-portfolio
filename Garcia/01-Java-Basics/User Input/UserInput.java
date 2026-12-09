import java.util.Scanner;

public class UserInput{
    public static void main(String[] args){
        final double WRITTEN_WORK = 0.20;
        final double PERFORMANCE_TASK = 0.50;
        final double EXAM = 0.30;
        final double PASSING_GRADE = 75;
        final double EXAM_TOTAL = 100;
        
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double writtenWork = input.nextDouble();
        double performanceTask = input.nextDouble();
        
        double gradeBeforeExam = (writtenWork * WRITTEN_WORK) + (performanceTask * PERFORMANCE_TASK);
        double examScoreNeeded = (PASSING_GRADE - gradeBeforeExam) / EXAM;
        double highestPossible = gradeBeforeExam + (EXAM_TOTAL * EXAM);
        
        System.out.println("Name: " + name);
        System.out.printf("Written Work: %.2f%n", writtenWork);
        System.out.printf("Performance Task: %.2f%n", performanceTask);
        System.out.printf("Grade Before Exam: %.2f%n", gradeBeforeExam);
        System.out.printf("Exam Score Needed: %.2f%n", examScoreNeeded);
        System.out.printf("Highest Possible Grade: %.2f%n", highestPossible);
        
        input.close();
    }
}