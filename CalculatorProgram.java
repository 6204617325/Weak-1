
import java.util.Scanner;

public class CalculatorProgram {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first number:");
        int x=sc.nextInt();
        System.out.println("Enter second number:");
        int y= sc.nextInt();

        //addition
        int add = x+y;
        int sub = x-y;
        int mul = x*y;
        int div = x/y;

        System.out.println("addition =" +add);
        System.out.println("subtraction ="+ sub);
        System.out.println("multiplaction = "+ mul);
        System.out.println("division = " + div);
    }
}
