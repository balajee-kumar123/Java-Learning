import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please Enter a number : ");
        int num = input.nextInt();

        int i = 1;
        long multiplication = 1;
        while (i <= num) {
            multiplication = multiplication * i;
            i++;

            
        }
        System.out.println(multiplication);

        input.close();
    }   
}
