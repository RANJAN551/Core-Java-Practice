package Practice.Arithmetic_Operator;
import java.util.Scanner;

public class Arithmetic_Operator_2 {
    public static void main(String[]args){
        Scanner input =  new Scanner(System.in);

       int num1, num2, result;
       double result2;

       System.out.printf("Enter 1st Number: ");
       num1 = input.nextInt();
       System.out.printf("Enter 2nd Number: ");
       num2 = input.nextInt();

        result = num1 + num2;
        System.out.println("Sum "+result);
        result = num1 - num2;
        System.out.println("Sub "+result);
        result = num1 * num2;
        System.out.println("Multiplication "+result);
        result2 = (double) num1 / num2;
        System.out.println("Div "+result2);
        result = num1 % num2;
        System.out.println("Reminder "+result);
    }
}
