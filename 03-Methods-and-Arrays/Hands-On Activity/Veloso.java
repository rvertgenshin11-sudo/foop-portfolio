import java.util.Scanner;

public class Veloso{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[] number = new int[5];
        
        System.out.printf("Your favorite numbers are:");
        for(int i = 0; i < 5; i++){
            number[i] = input.nextInt();
        }
        
        for(int i = 0; i < 5; i++){
            System.out.printf("Number %d: %d%n", i+1, number[i]);
        }
    }
        
}
