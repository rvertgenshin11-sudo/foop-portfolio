import java.util.Scanner;

public class Veloso{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        char type = input.next().toUpperCase().charAt(0);
        int days = input.nextInt();
        
        double ratePerDay;
        if (type == 'R') {
            ratePerDay = 20.00;
        }else if (type == 'F') {
            ratePerDay = 10.00;
        }else {
            ratePerDay = 5.00;
        }
        
        double fine = days * ratePerDay;
        
        String status;
        if (fine >= 100.00){
            status = "Suspended";
        }else{
            status = "Allowed";
        }
        
        System.out.printf("Borrower: %s%nDays Overdue: %d%n", name, days);
        System.out.printf("Fine: P%.2f%nBorrowing: %s%n", fine, status);
    }
}