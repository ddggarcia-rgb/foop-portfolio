import java.util.Scanner;

public class GradeClassification{
    public static void main(String[] args) {
        Scanner dre = new Scanner(System.in);
        int count = 1;
        int pass = 0;
        int fail = 0;
        int amount = dre.nextInt();
        int[] grades = new int[amount];
        for (int number = 0; number < amount; number++) {
            System.out.println("Enter grade %d: ");
            grades[number] = dre.nextInt();
            count++;
            if (grades[number] >= 75) {
                pass++;
            } else {
                fail++;
            }
        }
        System.out.printf("Results:%nPass: %d%nFail: %d", pass, fail);
    }
}