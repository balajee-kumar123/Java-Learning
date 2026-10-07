import java.util.Scanner;

public class question4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        
        
        for (int i = num - 1; i > 0; i--) {
            num = num * i;
        }
        System.out.println(num);
        input.close();
    }

}
