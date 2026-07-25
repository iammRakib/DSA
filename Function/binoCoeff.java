package Function;
import java.util.*;
class binoCoeff
{
    public static int factorial(int n)
    {
        int f = 1;
        for(int i=1 ; i<=n ; i++)
        {
            f = f*i;
        }
        return f;
    }
    public static int binomialCoeff(int n, int r)
    {
        int fact_n = factorial(n);
        int fact_r = factorial(r);
        int fact_nr = factorial(n-r);
        return fact_n / ( fact_r * fact_nr );
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter binomial coefficient (n) : ");
        int n = sc.nextInt();
        System.out.println("Enter binomial coefficient (r) : ");
        int r = sc.nextInt();
        System.out.println(binomialCoeff(n,r));
        sc.close();
    }
}