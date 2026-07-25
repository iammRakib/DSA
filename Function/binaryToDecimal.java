package Function;
import java.util.*;
public class binaryToDecimal 
{
    public static void binary(int binNum){
        int myNum = binNum;
        int pow = 0;
        int decNum = 0;
        while(binNum > 0){
            int ld = binNum % 10;
            decNum = decNum + (ld * (int)Math.pow(2,pow));
            pow++;
            binNum = binNum/10;
        }
        System.out.println("Decimal no. of " + myNum + " is " + decNum);

    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the binary number : ");
        int n = sc.nextInt();
        binary(n);
        sc.close();
    }
}
