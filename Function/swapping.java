// take two numbers as input and swap them using a third variable
package Function;
import java.util.*;
class swapping
{
    public static void swap(int a, int b)
    {
        int temp;
        temp = a;
        a = b;
        b = temp;
        System.out.println("After swapping: a = " + a + ", b = " + b);
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        sc.close();
        System.out.println("Enter two numbers to swap:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        swap(a, b);
    }
}