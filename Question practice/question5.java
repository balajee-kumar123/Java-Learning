import java.util.Scanner; 
public class question5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = input.nextInt();
        int sum = 0;

        for (; num >0; num/=10 ) {
            sum += num%10;
            
            
        }
        System.out.print(sum);
        input.close();
        
    }   
}

