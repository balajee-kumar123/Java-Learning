import java.util.Scanner;
public class NumberOfOcccur {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a Number which number you want Search : ");
        int num2 = input.nextInt();
        int[] num = ArrayUtility.arrayInput();
        int i = 0;
        int j = 0;
        while (i < num.length) {
            if (num2 == num[i]) {
                j = j + 1;                
            }
            i++;
        }
        System.out.println(num2 + " occurs " + j + " times.");
        input.close();
    }
}
