import java.util.Scanner;

public class Veloso{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        double weight = input.nextDouble();
        double heightcm = input.nextDouble();
        
        double heightm = heightcm / 100.0;
        
        double bmi = weight / (heightm * heightm);
        
        final double NBMI = 18.5;
        final double OBMI = 25.0;
        
        boolean normal = bmi > NBMI && bmi < OBMI;
        
        System.out.printf("Name: %s%nWeight: %.2f kg", name, weight);
        System.out.printf("%nHeight: %.2f m", heightm);
        System.out.printf("%nBMI: %.2f", bmi);
        System.out.printf("%nNormal BMI: %b%n", normal);
        
    }
}