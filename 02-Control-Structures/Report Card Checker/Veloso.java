import java.util.Scanner;

public class Veloso{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        int grade = input.nextInt();
        int grade2 = input.nextInt();
        int grade3 = input.nextInt();
        int grade4 = input.nextInt();
        
        double ave = (double)(grade + grade2 + grade3 + grade4) / 4.0;
        
        String descriptor;
        if (ave >= 90){
            descriptor = "Outstanding";
        }else if (ave >= 85){
            descriptor = "Very Satisfactory";
        }else if (ave >= 80){
            descriptor = "Satisfactory";
        }else if (ave >= 75){
            descriptor = "Fairly Satisfactory";
        }else{
            descriptor = "Did Not Meet Expectations";
        }
        
        String remark;
        if (ave >= 75){
            remark = "Passed";
        }else{
            remark = "Failed";
        }
        
        String honor;
        if (ave >= 98){
            honor = "With Highest Honors";
        } else if (ave >= 95 && ave <= 97){
            honor = "With High Honors";
        } else if (ave >= 90 && ave <= 94){
            honor = "With Honors";
        } else{
            honor = "None";
        }
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Average: %.2f%nDescriptor: %s%n", ave, descriptor);
        System.out.printf("Remarks: %s%nHonor: %s%n", remark, honor);
    }
}