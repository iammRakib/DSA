package TwoD_Array;
public class staircaseSearch 
{
    public static boolean searchM(int matrix[][] , int key)
    {
        int row  = 0 , col = matrix[0].length-1;  // row = 0 , Means first row (top)
                                                 // col = matrix[0].length - 1 , Means last column (rightmost)
                                                // So you're starting at: ➡️ top-right corner (0, last column)
        while(row < matrix.length && col >= 0)
        {
            if(matrix[row][col] == key)
            {
                System.out.println("key found at index : " + row + "," + col);
                return true;
            }
            else if(key < matrix [row][col])
            {
                col--;
            }
            else
            {
                row++;
            }
        }
        System.out.println("key not found");
        return false;
    }
    public static void main(String[] args)
    {
        int matrix[][] = {{10,20,30,40},{15,25,35,45},{27,29,37,48},{32,33,39,50}};
        int key = 48;
        searchM(matrix,key);
    }
}
