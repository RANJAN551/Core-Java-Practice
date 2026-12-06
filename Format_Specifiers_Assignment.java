package Practice.Format_Specifiers;

public class Format_Specifiers_Assignment {
    public static void main(String[]args){

        int orderId = 4321;
        String product = "LAPTOP";
        int price = 99999;
        String rating = "NICE";
        char grade = 'A';
        boolean inStock = true;

        System.out.printf("int orderId: %d\n", orderId);
        System.out.printf("String product: %s\n", product);
        System.out.printf("int price: %d\n", price);
        System.out.printf("String rating: %s\n", rating);
        System.out.printf("char grade: %c\n", grade);
        System.out.printf("boolean inStock: %b\n",inStock);
    }
}
