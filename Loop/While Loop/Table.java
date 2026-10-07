import java.util.Scanner;
public class Table {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please Enter a number : ");
        int table = input.nextInt();

        int num = 1;
        while (num <= 10) {
            System.out.println(table + " x " + num + " = " + (table * num));
            num++;
        }
        
        input.close();
    }
}