import java.util.Scanner;
public class PerimeterOfRectangle {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Length of Rectangle : ");
        int length = input.nextInt();
        System.out.print("Enter Breadth of Rectangle : ");
        int breadth = input.nextInt();

        int perimeter = 2 * (length + breadth);
        System.out.print("Perimeter of Rectangle is = " + perimeter);
        
        input.close();
    }
}