package Array;
public class largest_smallest 
{
    public static int getlargest(int arr[])
    {
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for(int i = 0 ; i<arr.length ; i++)
        {
            if(largest < arr[i])
            {
                largest = arr[i];
            }
            if(smallest > arr[i])
            {
                smallest = arr[i]; 
            }
        }
        System.out.println("smallest number in the array is : " + smallest);
        return largest;
    }
    public static void main(String[] args)
    {
        int arr[] = {10,6,5,9,11};
        System.out.println("largest number in the array is : " + getlargest(arr));
    }    
}
