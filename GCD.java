import java.util.*;

public class GCD
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter two numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int x = a;
        int y = b;

        while(y != 0)
        {
            int temp = y;
            y = x % y;
            x = temp;
        }

        System.out.println("GCD = " + Math.abs(x));

        sc.close();
    }
}