import java.util.Scanner;
public class FloatProduct {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 1st Number : ");
        float firstNUm = input.nextFloat();
        System.out.print("Enter 2nd Number :");
        float secondNum = input.nextFloat();


        System.out.println("product of Two Number = " + (firstNUm * secondNum));

        input.close();
    }
    
}
