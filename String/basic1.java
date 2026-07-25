package String;
public class basic1 
{
    public static void concat(String str)
    {
        for(int i=0; i<str.length() ; i++)
        {
            System.out.print(str.charAt(i)+" ");
        }
        System.out.println();
        System.out.print(str.length());
        System.out.println();
    }
    public static void main(String args[])
    {
        String firstN = "Sk";
        String lastN = "Rakib";
        String str = firstN + " " + lastN;
        concat(str);
    }
}
