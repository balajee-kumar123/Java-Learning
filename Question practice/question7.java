import java.util.Scanner;
public class question7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num1 = input.nextInt();
        System.out.print("Enter a number:");
        int num2 = input.nextInt();
        System.out.print("Enter a number: ");
        int num3 = input.nextInt();
        

        int num4 = Small(num1,num2,num3);
        int Gcf  = Gcf(num4,num1,num2,num3);
        System.out.println(Gcf);
        input.close();
    }
    public static int Gcf(int num4,int num1,int num2,int num3) {
        for (int i = num4; num4>=1;i--) {
            if (num1 % i ==0 && num2 % i == 0 && num3 % i == 0) {
                return i;
            }

        }
        return 0;
        

    }
    public static int Small(int num1, int num2, int num3) {

        if (num1<num2 && num1<num3) {
            return num1;
        }
        else if (num2<num3) {
            return num2;
        }
        else {
            return num3;
        }

    } 
    
}
