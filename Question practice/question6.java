import java.util.Scanner;

public class question6 {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num1 = input.nextInt();
        System.out.print("Enter a number: ");
        int num2 = input.nextInt();
        System.out.print("Enter a number: ");
        int num3 = input.nextInt();
        

        int result = lcm(num1,num2,num3);
        System.out.println(result);


        
        input.close();
        

    }
    

    public static int lcm(int num1, int num2, int num3) {
        for (int i = 2;i<= num1*num2*num3;i++) {
            if (i % num1 ==0 && i % num2 == 0 && i % num3 ==0) {
                return i;
            }
        }
        return 0;
        
        

    }

}