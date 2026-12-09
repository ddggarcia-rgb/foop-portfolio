public class Format{
    public static void main(String[] args){
        String mountain = "Mount Apo";
        int height = 2954;
        float heightFeet = 3.28084f;
        double quickmaths = height * heightFeet;
        
        System.out.printf("Mountain: %s%n", mountain);
        System.out.printf("Height: %d meters %n", height);
        System.out.printf("Height in feet: %.2f%n", quickmaths);
        
    }
}