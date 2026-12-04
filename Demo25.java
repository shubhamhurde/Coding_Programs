//find the kth smallest element from array
//arr = {3, 2, 1, 5, 6, 4};
//k = 2;
import java.util.Arrays;
class Demo25
{
   public static void main(String[] args)
   {
      int arr[] = {3, 2, 1, 5, 6, 4};
      int k = 2;

      Arrays.sort(arr);
     
      System.out.println(arr[arr.length-(arr.length-k)]);

   }
}