package TwoD_Array;
public class diagonalSum 
{
    public static int diagonalS(int mtrx[][])
    {
        int sum = 0;
        // brute force approach O(n^2 )
       /*  for(int i=0 ; i<=mtrx.length ; i++)
        {
            for(int j=0 ; j<=mtrx.length-1 ; j++)
            {
                if(i==j)
                {
                    sum+= mtrx[i][j];
                }
                else if(i+j == mtrx.length-1)
                {
                    sum+= mtrx[i][j];
                }
            }
        }*/
       for(int i=0 ; i<mtrx.length ; i++)
       {
        // primary digonal
        sum += mtrx[i][i]; 
        // sceondarybdiagonal
        if(i!=mtrx.length-1-i)
        {
            sum+= mtrx[i][mtrx.length-i-1];
        }
       }
        return sum;
    }
    public static void main(String[] args)
    {
        int mtrx[][] = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        System.out.println(diagonalS(mtrx));
    }
}
