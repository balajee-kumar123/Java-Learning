import java.util.Scanner;

public class OddEven {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a Number : ");
        int num = input.nextInt();

        if (num >> 2 == 0000) {
            System.out.println(num + " is an EVEN Number");
        }
        else if (num == 0) {
            System.out.println(num + " is ZERO");
        }
        else {
            System.out.println(num + " is an ODD Number");
        }
        input.close();
    }
    
}
