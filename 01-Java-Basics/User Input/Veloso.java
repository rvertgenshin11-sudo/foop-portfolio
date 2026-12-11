import java.util.Scanner; 

public class Veloso {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double WWPASS = .20;
        final double PTPASS = .50;
        final double EXAMPASS = .30;
        final double PASSING = .75;
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        System.out.print("Written Work Score: ");
        double ww = input.nextDouble();
        System.out.print("Performance Task Score: ");
        double pt = input.nextDouble();
        double gbe = ( (ww * WWPASS) + (pt * PTPASS) );
        double esn = (((75 - gbe) / EXAMPASS ));
        double hps = (gbe + (EXAMPASS * 100));

        System.out.printf("%nName: %s%nWritten Work: %.2f", name, ww);
        System.out.printf("%nPerformance Task: %.2f", pt);
        System.out.printf("%nGrade Before Exam: %.2f", gbe);
        System.out.printf("%nExam Score Needed: %.2f", esn);
        System.out.printf("%nHighest Possible Grade: %.2f", hps);
    }
}