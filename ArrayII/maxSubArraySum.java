// Brute force technique
package ArrayII;
public class maxSubArraySum 
{
    public static void print_Max_SubArray(int array[])
    {
        int currSum = 0;
        int MaxSum = Integer.MIN_VALUE;
        for(int i = 0 ; i<array.length ; i++)
        {
            int start = i;
            for(int j=i ; j<array.length ; j++)
            {
                int end = j;
                currSum = 0;
                for (int k=start ; k<=end ; k++)
                {
                    currSum = currSum + array[k];
                }
                System.out.println(currSum);
                if(MaxSum < currSum)
                {
                    MaxSum = currSum;
                }
            }
            System.out.println();
        }
        System.out.println("Maximum sum : " + MaxSum);
    }
    public static void main(String[] args)
    {
        int array[] = {1,-2,6,-1,3};
        print_Max_SubArray(array);
    }
}

// Time complexity = o(n)^3