package Practice.Arithmetic_Operator;
import java.util.Scanner;

public class Arithmetic_Operator_3 {

    public static void main(String[]args){
        Scanner input = new Scanner (System.in);

        int Quantity;
        double Price, Discount, TotalBill, FinalPrice;

        System.out.printf("Enter Product Price: ");
        Price = input.nextDouble();
        System.out.printf("Enter Quantity: ");
        Quantity = input.nextInt();
        System.out.printf("Enter Product Discount: ");
        Discount = input.nextDouble();

        TotalBill = Price * Quantity;
        FinalPrice = TotalBill - Discount;

        System.out.println("Total Bill: "+TotalBill);
        System.out.println("Final Price: "+FinalPrice);


    }
}
