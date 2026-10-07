import java.util.Scanner;
public class ReverseNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter a number : ");
        int num = input.nextInt();


        int newnum = 0;
        while (num > 0) {
            int digit = num % 10 ;
            newnum = newnum * 10 + digit;
            num /= 10;
        }System.out.println(newnum);

        
        
        input.close();
    }
}
