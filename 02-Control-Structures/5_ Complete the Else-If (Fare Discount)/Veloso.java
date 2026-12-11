import java.util.Scanner;

public class Veloso{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String type = input.nextLine();
        
        final double fare = 13.00;
        final double discountf = fare * 0.80;
        
        if (type.equalsIgnoreCase("S")){
            System.out.println("Passenger: Student");
            System.out.printf("Fare: P%.2f%n", discountf);
        } else if (type.equalsIgnoreCase("C")){
            System.out.println("Passenger: Senior Citizen");
            System.out.printf("Fare: P%.2f%n", discountf);
        } else if (type.equalsIgnoreCase("P")){
            System.out.println("Passenger: PWD");
            System.out.printf("Fare: P%.2f%n", discountf);
        } else if (type.equalsIgnoreCase("R")){
            System.out.println("Passenger: Regular");
            System.out.printf("Fare: P%.2f%n", fare);
        }
    }
}