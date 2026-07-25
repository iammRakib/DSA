// Given an integer array nums, return true 
// if any value appears at least twice
//  in the array, and return false if every element is distinct

package ArrayII;
public class duplicate 
{
  public static boolean duplicateNum(int num[])
  {
    for(int i=0 ; i<num.length ; i++)
    {
        int temp = num[i];
        for(int j=i+1 ; j<num.length ; j++)
        {
            if(temp == num[j])
            {
                return true;
            }
        }
    }
    return false;
  }
    public static void main(String[] args)
  {
    int num[] = {1,2,3,5,6};
    boolean result = duplicateNum(num); 
    System.out.println(result);
  }
}
