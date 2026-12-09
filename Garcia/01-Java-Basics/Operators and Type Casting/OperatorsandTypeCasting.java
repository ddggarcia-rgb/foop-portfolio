public class OperatorsandTypeCasting{
    public static void main(String[] args){
        int totalSeconds = 4000;
        int s1 = 85;
        int s2 = 90;
        int s3 = 78;
        
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;
        double average = (double) (s1 + s2 + s3) / 3;
        
        System.out.println(totalSeconds + " seconds = " + hours + " hr " + minutes + " min " + seconds +" sec ");
        System.out.println("Average of " + s1 + ", " + s2 + ", " + s3 + " = " + average);
        System.out.println("Is " + totalSeconds + " even? " + (totalSeconds % 2 == 0));
    }
}