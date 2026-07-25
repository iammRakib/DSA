package Function;
import java.util.*;
class factorial 
{
    public static int fact(int n)
    {
        int f = 1;
        for(int i=1 ; i<=n ; i++)
        {
            f = f * i;
        }
        return f;
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        sc.close();
        System.out.println("Enter the number to find factorial : ");
        int n = sc.nextInt();
        fact(n);
        System.out.println("Factorial of " + n + " is: " + fact(n));
    }
}

