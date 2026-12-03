//Separate and count Even and Odd element in a given array
class Demo9
{
   public static void main(String[] args)
   {
      int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
     
      int evenCount = 0;
      int oddCount = 0;

      for(int i=0; i<=arr.length-1; i++)
      { 
        if((arr[i] % 2) == 0)
        {
           evenCount++;
        }
        else
        {
           oddCount++;
        }
      }
      System.out.println("count of even is "+evenCount);
      System.out.println("count of even is "+oddCount);
   } 
}