//Find the second smallest element in given array
class Demo7
{
    public static void main(String[] args)
    {
       int[] arr = {10, 20, 15, 40, 50};

       int smallest = Integer.MAX_VALUE;
       int secondSmallest = Integer.MAX_VALUE;
 
       for(int i=0; i<=arr.length-1; i++)
       {
         if(smallest > arr[i]) 
         {
            secondSmallest = smallest;
            smallest = arr[i];
         }
         else if(secondSmallest > arr[i] && arr[i] > smallest)
         {
            secondSmallest = arr[i];
         }
       }
         System.out.println("Second smallest number is "+secondSmallest);
    }
}