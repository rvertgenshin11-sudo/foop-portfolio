import java.util.Scanner;

public class Veloso{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String item = input.nextLine();
        double price = input.nextDouble();
        double savings = input.nextDouble();
        
        double totalSaved = 0.0;
        int weeks = 0;
        
        while (totalSaved < price){
            weeks++;
            totalSaved += savings;
            System.out.printf("Week %d: P%.2f%n", weeks, totalSaved);
        }
        
        double extra = totalSaved - price;
        
        System.out.printf("Item: %s%nWeeks Needed: %d%nExtra Money: P%.2f%n", item, weeks, extra);
    }
}