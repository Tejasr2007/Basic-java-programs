import java.util.*;

public class LCM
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

        int gcd = Math.abs(x);
        int lcm = (a == 0 || b == 0) ? 0 :
                  Math.abs((a / gcd) * b);

        System.out.println("LCM = " + lcm);

        sc.close();
    }
}