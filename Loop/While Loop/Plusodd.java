
import java.util.Scanner;

public class Plusodd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter a number : ");
        int num = input.nextInt();
        
        int i = 1;
        int sum = 0;
        while (i <= num) {
            sum = sum + i;
            
            i = i + 2;

            
            
            
        }
        System.out.println(sum);
        

        input.close();
    }
    
}

