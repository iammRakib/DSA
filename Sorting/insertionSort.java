package Sorting;
public class insertionSort 
{
    public static void insertionS(int arr[])
    {
        for(int i=1 ; i<arr.length ; i++)
        {
            int current = arr[i];
            int previous = i-1;
            while(previous>=0 && arr[previous]>current)
            {
                arr[previous+1] = arr[previous];
                previous--;
            }
            arr[previous+1] = current;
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
        int arr[] = {9,6,1,2,3};
        insertionS(arr);
        priint(arr);
    }
}
// TC = n^2