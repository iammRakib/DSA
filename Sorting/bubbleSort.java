package Sorting;
public class bubbleSort 
{
    public static int bubble(int arr[])
    {
        int totalSwaps = 0;
        for(int turn = 0; turn<arr.length-1 ; turn++)
        {
            int swap = 0;
            for(int j = 0; j<arr.length-1-turn ; j++)
            {
                if(arr[j] > arr[j+1])
                {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swap++;
                    totalSwaps++;
                }
            }
            if(swap == 0)
            {
                break;   // if already sorted stop early
            }
        }
        return totalSwaps;
    }
    public static void priint(int arr[])
    {
        for(int i = 0; i<arr.length ; i++)
        {
            System.out.println(arr[i] + " ");
        }
    }
    public static void main(String[] args)
    {
        int arr[] = {1,3,5,2,9};
        int swaps = bubble(arr);
        priint(arr);
        System.out.println("Total swaps: " + swaps);
    }
}
// TC = n^2