import java.util.Scanner;

public class Veloso{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double perShirt = 285.00;
        final int Pack = 5;
        
        int pack = input.nextInt();
        input.nextLine();
        String name = input.nextLine();
        String size = input.nextLine();
        double money = input.nextDouble();
        
        char inSize = size.toUpperCase().charAt(0);
        int fullPack = pack / Pack;
        int loose = pack % Pack;
        double total = pack * perShirt;
        double balance = total - money;
        int percentMon = (int) ((money / total) * 100);
        boolean fullyPaid = money >= total;
        
        System.out.printf("Buyer: %s%nSize: %c%nShirts: %d%nPacks of 5: %d%nLoose Shirts: %d%nTotal Cost: P%.2f%nAmount Paid: P%.2f%nBalance: P%.2f%nPercent Paid: %d%%%nFully Paid: %b", name, inSize, pack, fullPack, loose, total, money, balance, percentMon, fullyPaid);
        
    }
}