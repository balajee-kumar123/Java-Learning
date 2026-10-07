import java.util.Scanner;
public class FbonacciSeries {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter a number : ");
        int num = input.nextInt();

        if (num < 0) {
            System.out.println("Invalid input! Please enter a non-negative integer.");
            input.close();
            return;
        }
        System.out.print("0 ");
        if (num == 0) {
            input.close();
            return;
        }
        System.out.print("1 ");


        int first = 0, second = 1;
        while (first + second <= num) {
            int third = first + second;
            System.out.print(third + " ");
            first = second;
            second = third;
        }
        input.close();
    }
    
}
