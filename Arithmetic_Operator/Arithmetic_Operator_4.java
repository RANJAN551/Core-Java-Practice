package Practice.Arithmetic_Operator;
import java.util.Scanner;
public class Arithmetic_Operator_4 {

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        int Bangla, English, Math, Total;
        double Average;

        System.out.print("Enter Bangla Marks: ");
        Bangla = input.nextInt();
        System.out.print("Enter English Marks: ");
        English = input.nextInt();
        System.out.print("Enter Math Marks: ");
        Math = input.nextInt();

        Total = Bangla + English + Math;
        Average = Total/3.0;

        System.out.println("Total Marks: "+Total);
        System.out.printf("Average: %.2f" , Average);





    }
}
