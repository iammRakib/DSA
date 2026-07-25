package Array;
public class linearSearch 
{
    public static int linear(int numbers[],int key)
    {
        for(int i=0 ; i<numbers.length ; i++)
        {
            if(numbers[i] == key)
            {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args)
    {
        int numbers[] = {2,5,7,9,12,45,69,78};
        int key = 72;
        int index = linear(numbers,key);
        if(index == -1)
        {
            System.out.println("Not Found");
        }
        else
        {
            System.out.println("Found at : " + index);
        }
    }
}
