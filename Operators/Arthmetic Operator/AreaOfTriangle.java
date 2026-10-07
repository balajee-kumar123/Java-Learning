import java.util.Scanner;
public class AreaOfTriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Base of Triangle : ");
        double base = input.nextFloat();
        System.out.print("Enter Height of Triangle : ");
        double height = input.nextFloat();

        double area = 0.5 * (base * height);
        System.out.print("Aera of Triangle is = " + area + " cms2");

        input.close();
    }
    
}
