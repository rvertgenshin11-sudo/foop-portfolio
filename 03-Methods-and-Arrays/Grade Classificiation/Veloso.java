import java.util.Scanner;

public class Veloso{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.printf("How Many Grades will you input?");
        int gradeCount = input.nextInt();
        int[] grade = new int[gradeCount];
        int pass = 0;
        int fail = 0;
        
    
        for(int i = 0; i < gradeCount; i++){
            grade[i] = input.nextInt();
            
            if (grade[i] >= 75){
                pass = pass + 1;
            }
            else{
                fail = fail + 1;
            }
        }
        
        System.out.printf("Results: %nPass: %d%nFail: %d", pass, fail);

    }
}