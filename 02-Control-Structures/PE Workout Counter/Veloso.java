import java.util.Scanner;

public class Veloso{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String exercise = input.nextLine();
        int sets = input.nextInt();
        int reps = input.nextInt();
        
        System.out.printf("Exercise: %s%n", exercise);
        
        for (int s = 1; s <= sets; s++){
            System.out.print("Set " + s + ":");
            for (int r = 1; r <= reps; r++){
                System.out.print(" " + r);
            }
            System.out.println();
        }
        
        System.out.println("Total Reps: " + (sets * reps));
    }
}