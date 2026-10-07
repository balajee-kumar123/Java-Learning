
import java.util.Scanner;
public class BitwiseNot {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Please Enter 1st Number : ");
        int first = input.nextInt();

        int third = ~ first;
        System.out.println(third + " This is the result of Bitwise Not Operator ");

        input.close();
    }
    
}
