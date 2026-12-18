package Practice.Get_User_Input;
import java.util.Scanner;
public class User_Input_1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String name;
        int age;
        int marks;
        char grade;

        System.out.print("Enter Your Name: ");
        name = input.nextLine();
        System.out.print("Enter Your Age ");
        age = input.nextInt();
        System.out.print("Enter Your Marks ");
        marks = input.nextInt();
        System.out.print("Enter Your Grade ");
        grade = input.next().charAt(0);

        System.out.println("\nstudent info");
        System.out.println("\nname: " + name);
        System.out.println("\nage: " + age);
        System.out.println("\nmarks: " + marks);
        System.out.println("\ngrade: " + grade);
    }
}
