// declaring - 
// int arr[] = new int[size];

// initializing - 
// int marks[] = new marks[100];
// Scanner sc = new Scanner(System.in);
// marks[0] = sc.nextInt();
// marks[1] = sc.nextInt();
 //  or 

// int marks[] = {67,77, 90};
// length of array - 
// array.length 
package Array;
import java.util.*;
class basic1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int marks[] = new int[5];
        System.out.println("Maths : ");
        marks[0] = sc.nextInt();
        System.out.println("Physics : ");
        marks[1] = sc.nextInt();
        System.out.println("Computer : ");
        marks[2] = sc.nextInt();
        int percentage  = (marks[0] + marks[1] + marks[2]) / 3;
        System.out.println("percatage awarded : " + percentage + "%");
        sc.close();
    }
}