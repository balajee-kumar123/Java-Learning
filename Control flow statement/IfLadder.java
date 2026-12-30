
import java.util.Scanner;
public class IfLadder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a vaalid number from (1-7) : ");
        int num = sc.nextInt();
        String n = "";
        
        if (num == 1 ) n  = "MONDAY";
        else if (num == 2 ) n = ("TUESDAY");
        else if (num == 3 ) n = ("WEDNESDAY");
        else if (num == 4 ) n = ("THURSDAY");
        else if (num == 5 ) n = ("FRIDAY");
        else if (num == 6 ) n = ("SAATURDAY");
        else if (num == 7 ) n = ("SUNDAY");
        else   n = ("INVALID NUMBER");
        System.out.println(n);
        
        sc.close();
        

    }
}
