package Sorting;
public class selectionSort 
{
    public static void selectionS(int arr[])
    {
        for(int i = 0; i<arr.length-1 ; i++)
        {
            int minPosition = i;
            for(int j = i+1 ; j<arr.length ; j++)
            {
                if(arr[minPosition] > arr[j])
                {
                    minPosition = j;
                }
            }
            int temp = arr[minPosition];
            arr[minPosition] = arr[i];
            arr[i] = temp;
        }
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
        selectionS(arr);
        priint(arr);
    }
}
// TC = n^2