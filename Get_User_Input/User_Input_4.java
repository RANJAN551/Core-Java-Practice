package Practice.Get_User_Input;
import java.util.Scanner;

public class User_Input_4 {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        String CustomerName;
        String ProductName;
        int Quantity;
        long ProductPrice;
        float Rating;
        char CouponCode;
        boolean IsExpressDelivery;
        String DeliveryAddress;

        System.out.printf("Enter Your Customer Name");
        CustomerName = input.nextLine();
        System.out.printf("Enter Product Name");
        ProductName = input.nextLine();
        System.out.printf("Enter Quatity");
        Quantity= input.nextInt();
        System.out.printf("Enter Product Price");
        ProductPrice = input.nextLong();
        System.out.printf("Enter Rating");
        Rating = input.nextFloat();
        System.out.printf("Enter Coupon Code");
        CouponCode = input.next().charAt(0);
        System.out.printf("Enter Is Express Delivery");
        IsExpressDelivery = input.nextBoolean();
        input.nextLine();
        System.out.printf("Enter Delivery Address");
        DeliveryAddress = input.nextLine();

        System.out.println("\n----Customer Info----");
        System.out.println("\nCustomer Name "+CustomerName);
        System.out.println("\nProduct Name "+ProductName);
        System.out.println("\nQuantity "+Quantity);
        System.out.println("\nProduct Price "+ProductPrice);
        System.out.println("\nRating "+Rating);
        System.out.println("\nCoupon Code "+CouponCode);
        System.out.println("\nIs Express Delivery "+IsExpressDelivery);
        System.out.println("\nDelivery Address "+DeliveryAddress);

    }

}
