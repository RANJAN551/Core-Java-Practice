package Practice.Get_User_Input;
import java.util.Scanner;

public class User_Input_3 {

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        String FullName;
        byte Age;
        short BirthYear;
        String Height;
        String Weight;
        long MobileNumber;
        double MonthlyIncome;
        String BloodSign;
        String HomeCity;
        boolean IsStudent;

        System.out.printf("Enter Your Full Name ");
        FullName = input.nextLine();
        System.out.printf("Enter Your Age ");
        Age = input.nextByte();
        System.out.printf("Enter Your Birth Year ");
        BirthYear = input.nextShort();
        input.nextLine();
        System.out.printf("Enter Your Height ");
        Height = input.nextLine();
        System.out.printf("Enter Your Weight ");
        Weight = input.nextLine();
        System.out.printf("Enter Your Mobile Number ");
        MobileNumber = input.nextLong();
        System.out.printf("Enter Your Monthly Income ");
        MonthlyIncome = input.nextDouble();
        input.nextLine();
        System.out.printf("Enter Your Blood Sign ");
        BloodSign = input.nextLine();
        System.out.printf("Enter Your Home City ");
        HomeCity = input.nextLine();
        System.out.printf("You Are A Student ");
        IsStudent = input.nextBoolean();


        System.out.println("\n---MY INFO---");
        System.out.println("\nFull Name: "+FullName);
        System.out.println("\nAge: "+Age);
        System.out.println("\nBirth Year: "+BirthYear);
        System.out.println("\nHeight: "+Height);
        System.out.println("\nWeight: "+Weight);
        System.out.println("\nMobile Number: "+MobileNumber);
        System.out.println("\nMonthly Income: "+MonthlyIncome);
        System.out.println("\nBlood Sign: "+BloodSign);
        System.out.println("\nHome City: "+HomeCity);
        System.out.println("\nIs Student: "+IsStudent);

    }
}
