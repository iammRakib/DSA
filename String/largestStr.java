// use compare to function 
// example : 
// str1.compareTo(str2)
//   0 : equals
// < 0 : -ve str1 < str2
// > 0 : +ve str1 > str2 
// comparing lexographically
package String;
public class largestStr
{
    public static void main(String[] args)
    {
        String fruits[] = {"mango" , "banana" , "orange"};
        String largest = fruits[0];
        for(int i=1 ; i<fruits.length ; i++)
        {
            if(largest.compareTo(fruits[i]) < 0)
            {
                largest = fruits[i]; 
            }
        }
        System.out.println(largest);
    }
}
