import java.util.Scanner;

public class GradesMark {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Your Marks Percentage (1-100 only) = ");
        int marks = input.nextInt();

        if (marks > 90) {
            System.out.println("You Got " + marks + "% Marks 'CONGRATULATIONS'");
            System.out.println("You Got Grade 'A' ");
        }
        else if (marks > 75) {
            System.out.println("You Got " + marks + "% Marks 'CONGRATULATIONS'");
            System.out.println("You Got Grade 'B' ");
        }
        else if (marks > 60) {
            System.out.println("You Got " + marks + "% Marks 'CONGRATULATIONS'");
            System.out.println("You Got Grade 'C' ");
        }
        else if (marks >= 30) {
            System.out.println("You Got " + marks + "% Marks 'You have to give your Best'");
            System.out.println("You Got Grade 'D' ");
        }    
        else {
            System.out.println("You Got " + marks + "% Marks 'you are FAil'");
            System.out.println("You Got Grade 'F' ");
        }

        input.close();
    }
    
}
