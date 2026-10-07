import java.util.Scanner;
public class BitwiseRight {


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Please Enter 1st Number : ");
        int first = input.nextInt();
        System.out.print("Now, Enter 2nd Number : ");
        int second = input.nextInt();

        int third = first >> second;
        System.out.println(third + " This is the result of Bitwise Rightt shift operator ");

        input.close();
    }
}    
