import java.util.Scanner;
public class question8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        reverse(num);
        

        input.close();

    }
    public static void reverse(int num) {
        for (; num>0;num/=10) {
            int renum = num%10;
            System.out.print(renum);
        }
        


    }    
}
