import java.util.Scanner;
public class PrimeNum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter a number : ");
        int num = input.nextInt();
        
    
        boolean isPrime = true;
        int check = num -1;
        
        while (check > 1) {
            if (num % check ==0) {
                isPrime = false;
                
            }    
            check--;
        }
        if (isPrime) {
            System.out.print("It is a PRIME number");
        }else {
            System.out.println("It is not a Prime number");
        }
        
        input.close();
    }
}