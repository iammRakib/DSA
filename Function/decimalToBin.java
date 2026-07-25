package Function;
import java.util.*;
public class decimalToBin 
{
    public static void Deci(int n){
        int myNum = n;
        int pow = 0;
        int binNum = 0;
        
        while(n > 0){
            int remainder = n % 2;
            binNum = binNum + (remainder * (int)Math.pow(10,pow));
            pow++;
            n = n/2;
        }
        System.out.println("Binary form of " + myNum + " is " + binNum);
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the decimal number : ");
        int n = sc.nextInt();
        Deci(n);
        sc.close();
    }
}
