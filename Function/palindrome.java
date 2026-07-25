package Function;
import java.util.*;
public class palindrome 
{
    public static void palii(int n)
    {
        int reverse = 0;
        int original = n;
        while(n != 0)
        {
            reverse = reverse * 10 + (n%10);
            n = n/10;
        }
        System.out.println("reverse is : " + reverse);
        if(original == reverse)
        {
            System.out.println("palindrome");
        }
        else{
            System.out.println("Not palindrome");
        }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no : ");
        int n = sc.nextInt();
        palii(n);
        sc.close();
    }
}
