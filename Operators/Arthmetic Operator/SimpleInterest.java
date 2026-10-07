import java.util.Scanner;
public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Princle Amount Rs");
        int principle = input.nextInt();
        System.out.print("Enter Rate of Interest : ");
        float rate = input.nextFloat();
        System.out.print("Enter how many years you browing this money : ");
        float year = input.nextFloat();

        float interest = (principle * rate * year) * 100;
        System.out.println("Your Simple Interest is Rs" + interest);

        input.close();








        

    }

    
}
