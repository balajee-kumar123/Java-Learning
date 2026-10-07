import java.util.Scanner;

public class PosNegNum {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a Number : ");
        int num = input.nextInt();

        if (num > 0) {
            System.out.println(num + " is Positive Number");
        }
        else if ( num == 0 ) {
            System.out.println(num + "  is ZERO");
        }
        else {
            System.out.println(num + " is Negative Number");
        }

        input.close();
    }
    
    
}
