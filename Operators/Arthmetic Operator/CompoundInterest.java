import java.util.Scanner;
public class CompoundInterest {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Principle Amount : ");
        int principle = input.nextInt();
        System.out.print("Enter Rate of Compound Interest : ");
        float rate = input.nextFloat();
        System.out.print("Enter How many years you browing money :");
        float year = input.nextFloat();

        double CI = principle * Math.pow((1 + rate/100),year);
        System.out.println("Your compound Interest is Rs" + CI);

        input.close();
        
    }
}
