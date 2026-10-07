import java.util.Scanner;
public class Swap {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter 1st Number = ");
        int firstNum = input.nextInt();
        
        System.out.print("Enter 2nd Number = ");
        int SecondNum = input.nextInt();
        int swapNum = firstNum;
        firstNum = SecondNum;
        SecondNum =swapNum;
        System.out.println("I'm Just Swaping Numbers ");
        System.out.print("first number = "+ firstNum  + "\nSecond number = " + SecondNum);
        input.close();
    }
    
}
