import java.util.Scanner;

public class GrtOfThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter 1st Number : ");
        int num1 = input.nextInt();
        System.out.print("Enter 2nd Number : ");
        int num2 = input.nextInt();
        System.out.print("Enter 3rd Number : ");
        int num3 = input.nextInt();

        if (num1 == num2 && num2 == num3) {
            System.out.println("All Are Equal Numbers");
        }
        else if (num1 >= num2 && num1 >= num3) {
            System.out.println(num1 + " is Greatest of Three Numbers");
        }

        
        else if (num2 >= num3 ){
            System.out.println(num2 + " is Greatest of Three Numbers");
        }
        else {
            System.out.println(num3 + " is Greatest of Three Numbers");
        }

        input.close();
    }
}    