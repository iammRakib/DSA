package Array;
public class pairs
{
    public static void pairss(int num[])
    {
        for(int i = 0 ; i<num.length ; i++)
        {
            int current = num[i];
            for(int j = i+1 ; j<num.length ; j++)
            {
                System.out.print("(" + current + "," + num[j] + ")");
            }
            System.out.println();
        }
    }
    public static void main(String[] args)
    {
        int num[] = {2,4,5,7,9};
        pairss(num);
    }
}
// total number of pairs = n(n-1)/2 
// T.C = n^2  (nested loop) 