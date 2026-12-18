package Practice.Arithmetic_Operator;

public class Arithmetic_Operator_1 {

    public static void main (String[] args){
        int num1, num2, result;
        double result2;
        num1 = 30;
        num2 = 20;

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
