import java.util.*;
public class swapWithoutUsingTemp {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();//1
        int b=sc.nextInt();//2
        a=a+b;//3
        b=a-b;//1
        a=a-b;
        System.out.println("a="+a);
        System.out.println("b="+b);
    }
}
