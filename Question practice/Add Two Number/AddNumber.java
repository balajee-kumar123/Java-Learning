import java.util.Scanner;
public class AddNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        int num = input.nextInt();
        
        System.out.print("Enter 2nd number: ");
        int num2 = input.nextInt();
        int sum1 = num + num2;
        System.out.print("The Sum of Two Number is: "+ sum1);
        input.close();

        
    }
}