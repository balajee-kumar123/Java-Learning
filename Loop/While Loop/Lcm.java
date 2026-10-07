import java.util.Scanner;
public class Lcm {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Please Enter a number : ");
        int first = input.nextInt();
        System.out.print("Now, Enter a Second number : ");
        int second = input.nextInt();

        int i = 1;
        while (i <= second) {
            int factor = first * i;
            
            if (factor % second == 0) {
                System.out.println(factor);
                break;
            }
            i++;
            // System.out.println(factor);

        }
        input.close();
    }
    
}
