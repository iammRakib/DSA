package Array;
public class reverse 
{
    public static void swap(int arr[])
    {
        int first = 0;
        int last = arr.length - 1 ;
        while(first<last)
        {
            int temp = arr[last];
            arr[last] = arr[first];
            arr[first] = temp;
            first++;
            last--;
        }
    }
    public static void main(String[] args)
    {
        int arr[] = {1,4,5,7,9};
        swap(arr);
        for(int i = 0 ; i<arr.length ; i++){
            System.out.print(arr[i]);
        }
        System.out.println(); 
    }    
}
