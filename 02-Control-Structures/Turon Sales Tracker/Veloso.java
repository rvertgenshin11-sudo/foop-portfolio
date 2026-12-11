import java.util.Scanner;

public class Veloso{
    public static void main(String[] args){
        final double price = 15.00;
        final int pieceLimit = 120;
        Scanner input = new Scanner(System.in);
        int days = input.nextInt();
        
        int totalPieces = 0;
        int piecesSoldOut = 0;
        
        for (int day = 1; day <= days; day++) {
            int pieces = input.nextInt();
            System.out.println("Day " + day + ": " + pieces + " pieces");
            totalPieces += pieces;
            if (pieces >= pieceLimit){
                piecesSoldOut++;
            }
        }
        double sales = totalPieces * price;
        double average = (double) totalPieces / days;
        System.out.println("Total Pieces: " + totalPieces);
        System.out.printf("Total Sales: P%.2f%nAverage per Day: %.2f%nSold-Out Days: %d%n", sales, average, piecesSoldOut);
    }
}