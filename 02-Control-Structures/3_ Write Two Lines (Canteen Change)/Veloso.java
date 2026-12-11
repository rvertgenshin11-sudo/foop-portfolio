import java.util.Scanner;

public class Veloso{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        double price = input.nextDouble();
        int quantity = input.nextInt();
        double cash = input.nextDouble();
        double total = price * quantity;
        double change = cash - total;
        System.out.printf("Total: P%.2f%nCash: P%.2f%nChange: P%.2f%n", total, cash, change);
    }
}

