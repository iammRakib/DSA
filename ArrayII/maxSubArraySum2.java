// kadanes algorithm (optimmized code)
package ArrayII;
public class maxSubArraySum2 
{
    public static void kadanes(int arr[])
    {
        int mx = Integer.MIN_VALUE;
        int cs = 0;
        for(int i=0 ; i<arr.length ; i++)
        {
            cs = cs + arr[i];
            if(cs < 0)
            {
                cs = 0;
            }
            mx = Math.max(cs , mx); 
        }
    
        System.out.println("Maximum sum in array : " + mx);
    }
    public static void main(String[] args)
    {
        int arr[] = {-2,-3,4,-1,-2,1,5,-3};
        int smallest = 0;
        for( int i=0 ; i<arr.length ; i++)
        {
            if(arr[i] < smallest)
            {
                smallest = arr[i];
            }
        }
        System.out.println("Maximum negative in array : " + smallest);

        kadanes(arr);
    }
}
