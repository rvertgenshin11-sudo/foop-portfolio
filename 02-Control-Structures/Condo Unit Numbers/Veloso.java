import java.util.Scanner;

public class Veloso{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int firstf = input.nextInt();
        int lastf = input.nextInt();
        int unitsPerFloor = input.nextInt();
        
        int totalUnits = 0;
        for (int floor = firstf; floor <= lastf; floor++){
            if (floor == 13){
                continue;
            }
            System.out.print("Floor " + floor + ":");
            for(int unit = 1; unit <= unitsPerFloor; unit++){
                System.out.print(" " + (floor * 100 + unit));
                totalUnits++;
            }
            System.out.println();
        }
        System.out.println("Total Units: " + totalUnits);
    }
}