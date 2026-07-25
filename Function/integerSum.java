// Write a Java method to compute the sum of the 
// digits in an integer.

package Function;
import java.util.*;
public class integerSum
{
    public static void summ(int n)
    {
        int sum = 0;
        int ld = 0;
        while(n != 0)
        {
            ld = n%10;
            sum = sum + ld;
            n = n/10;
        }
        System.out.println("reverse is : " + sum);
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no : ");
        int n = sc.nextInt();
        summ(n);
        sc.close();
    }
}
