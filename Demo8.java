//how to copy elements from a single dimensional array to another array
import java.util.Arrays;
class Demo8
{
    public static void main(String[] args)
    {
       int[] arr = {10, 20, 30, 40, 50};
 
       int[] copy = new int[arr.length];

       for(int i=0; i<=arr.length-1; i++)
       {
          copy[i] = arr[i]; 
       }
       System.out.println(Arrays.toString(arr));
       System.out.println(Arrays.toString(copy));
    }
}