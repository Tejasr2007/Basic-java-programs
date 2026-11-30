import java.util.*;
public class finalBill
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Electronics");
        System.out.println("2. Clothing");
        System.out.println("3. Grocery");
        System.out.println("4. Furniture");
        System.out.println("Enter product category:");
        int category = sc.nextInt();
        System.out.println("Enter product price:");
        double price = sc.nextDouble();
        double discount = 0;
        switch(category)
        {
            case 1:
                discount = 10;
                break;

            case 2:
                discount = 20;
                break;

            case 3:
                discount = 5;
                break;

            case 4:
                discount = 15;
                break;

            default:
                System.out.println("Invalid Category");
                sc.close();
                return;
        }

        double finalBill = price - (price * discount / 100);
        System.out.println("Discount = " + discount + "%");
        System.out.println("Final Bill = " + finalBill);
    }
}