import java.util.*;

public class Armstrong
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        int original = n;
        int temp = n;
        int count = 0;
        int sum = 0;

        while(temp > 0)
        {
            count++;
            temp = temp / 10;
        }

        temp = n;

        while(temp > 0)
        {
            int digit = temp % 10;
            sum += (int)Math.pow(digit, count);
            temp = temp / 10;
        }

        if(original >= 0 && sum == original)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not Armstrong Number");

        sc.close();
    }
}