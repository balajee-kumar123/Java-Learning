import java.util.Scanner;
public class ArrayUtility {
    public static int[] arrayInput() {
        System.out.print("Please enter the Number of element : ");
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        int[] num1 = new int[num];

        int i = 0;
        while (i < num1.length) {
            System.out.print("Please Enter a Element no " + (i+1)+ ": ");
            num1[i] = input.nextInt();
            i++;
            
        }
        input.close();
        return num1;       
    }
    

    
}
