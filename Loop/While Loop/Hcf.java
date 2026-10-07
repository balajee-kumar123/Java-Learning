import java.util.Scanner;
public class Hcf {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Please Enter a number : ");
        int first = input.nextInt();
        System.out.print("Now, Enter a Second number : ");
        int second = input.nextInt();

        // int num = 1;
        while (first % second != 0) {
            int rem = first % second;
            first = second;
            second = rem;
        }  
        System.out.println(second);
 
        input.close();
    }
    
}
