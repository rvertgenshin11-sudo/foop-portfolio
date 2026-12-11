public class Veloso{
    public static void main(String[] args){
        int seconds = 4000;
        int s1 = 85;
        int s2 = 90;
        int s3 = 78;
        
        int hours = seconds / 3600;
        int remsec = seconds % 3600;
        int minutes = remsec / 60;
        int second = remsec % 60;
        
        double average = (double) (s1 + s2 + s3)/3;
        
        boolean even = (seconds % 2) == 0;
        
        System.out.printf("%d seconds = %d hr %d min %d sec%n", seconds, hours, minutes, second);
        System.out.printf("Average of %d, %d, %d = %.14f%n", s1, s2, s3, average);
        System.out.printf("Is 4000 even? %b", even);
    }
}