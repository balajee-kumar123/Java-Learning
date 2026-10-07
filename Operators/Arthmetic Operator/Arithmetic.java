import java.util.Scanner;
public class Arithmetic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 1st Number : ");
        int firstNum = input.nextInt();
        System.out.print("Enter 2nd Number : ");
        int SecondNum = input.nextInt();
        System.out.println("Sum of " + firstNum + " and " + SecondNum + " is = " + (firstNum + SecondNum));
        System.out.println("Subtraction of " + firstNum + " and " + SecondNum + " is = " + (firstNum - SecondNum));
        System.out.println("Multiplication of " + firstNum + " and " + SecondNum + " is = " + (firstNum * SecondNum));
        System.out.println("Division of " + firstNum + " and " + SecondNum + " is = " + (firstNum / SecondNum));
        System.out.println("Reminder of " + firstNum + " and " + SecondNum + " is = " + (firstNum % SecondNum));


       input.close(); 
    }
    
}
