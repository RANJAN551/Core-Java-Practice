package Practice.Get_User_Input;
import java.util.Scanner;

public class User_Input_2 {
    public static void main (String[]args){

        Scanner input = new Scanner(System.in);

        String brandname;
        String modelname;
        byte ram;
        short storage;
        String processor;
        float displaysize;
        double camera;
        long price;
        char colourcode;
        boolean isok;

        System.out.print("Enter Your Phone Brand Name ");
        brandname = input.nextLine();
        System.out.print("Enter Your Phone Model Name ");
        modelname = input.nextLine();
        System.out.print("Enter Your Phone Ram ");
        ram = input.nextByte();
        System.out.print("Enter Your Phone Storage ");
        storage = input.nextShort();
        input.nextLine();
        System.out.print("Enter Your Phone Processor ");
        processor = input.nextLine();
        System.out.print("Enter Your Phone Display Size ");
        displaysize = input.nextFloat();
        System.out.print("Enter Your Phone Camera ");
        camera = input.nextDouble();
        System.out.print("Enter Your Phone Price ");
        price = input.nextLong();
        System.out.print("Enter Your Phone Colourcode ");
        colourcode = input.next().charAt(0);
        System.out.print("Enter Your Phone Is Ok ");
        isok = input.nextBoolean();

        System.out.println("\n----Phone Info----");
        System.out.println("\nBrand name: "+brandname);
        System.out.println("\nModel name: "+modelname);
        System.out.println("\nRam: "+ram);
        System.out.println("\nStorage: "+storage);
        System.out.println("\nProcessor: "+processor);
        System.out.println("\nDisplay Size: "+displaysize);
        System.out.println("\nCamera: "+camera);
        System.out.println("\nPrice: "+price);
        System.out.println("\nColour Code: "+colourcode);
        System.out.println("\nIs Ok: "+isok);
    }
}
