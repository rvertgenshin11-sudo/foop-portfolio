import java.util.Scanner;

public class Veloso{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        double price = input.nextDouble();
        int stock = input.nextInt();
        double newPrice = input.nextDouble();
        
        CoopItem item = new CoopItem(name, price, stock);
        item.display();
        
        item.setPrice(newPrice);
        System.out.println("After price update:");
        item.display();
        
    }
}