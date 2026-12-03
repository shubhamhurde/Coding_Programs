//program to count Positive, Negative and Zero values in array
class Demo10
{
   public static void main(String[] args)
   {
      int[] arr = {10, -5, 0, 20, -15, 0, 30, -2};

      int Positive = 0;
      int Negative = 0;
      int Zero = 0;
 
      for(int i=0; i<=arr.length-1; i++)
      {
         if(arr[i] > 0)
           Positive++;
         else if(arr[i] < 0)
           Negative++;
         else
           Zero++;
      }
        System.out.println("Positive count: " + Positive);
        System.out.println("Negative count: " + Negative);
        System.out.println("Zero count: " + Zero);
   }
}