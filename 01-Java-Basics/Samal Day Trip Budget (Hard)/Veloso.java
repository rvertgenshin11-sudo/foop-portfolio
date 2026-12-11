import java.util.Scanner;

public class Veloso{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    final double boatFare = 60.00;
    final double beachFee = 150.00;
    final double cottage = 1500.00;
    
    String name = input.nextLine();
    int gSize = input.nextInt();
    int minutes = input.nextInt();
    double budget = input.nextDouble();
    
    double totalFare = boatFare * gSize;
    double totalFee = beachFee * gSize;
    double total = totalFare + totalFee + cottage;
    double perPerson = total / gSize;
    int hours = minutes / 60;
    int minutesLeft = minutes % 60;
    boolean withinBudget = perPerson <= budget;
    
    System.out.printf("Day Trip to \"Island Garden City of Samal\"%nLeader: %s%nGroup Size: %d%n", name, gSize);
    System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
    System.out.printf("%-14s%12.2f%n","Boat Fare", totalFare);
    System.out.printf("%-14s%12.2f%n","Entrance Fee", totalFee);
    System.out.printf("%-14s%12.2f%n","Cottage", cottage);
    System.out.printf("%-14s%12.2f%n","Total", total);
    System.out.printf("%-14s%12.2f%n","Per Person", perPerson);
    System.out.printf("Travel Time: %d hr %d min%n", hours, minutesLeft);
    System.out.printf("Within Budget: %b", withinBudget);
    }
}