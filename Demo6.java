//find the second largest element in a given array
class Demo6
{
   public static void main(String[] args)
   {
      int[] arr = {10, 20, 15, 40, 50};
 
      int largest = Integer.MIN_VALUE;
      int secondLargest = Integer.MIN_VALUE;
   
      for(int i=0; i<arr.length; i++)
      {
         if(arr[i] > largest)
         {
            secondLargest = largest;
            largest = arr[i];   
         }else if(secondLargest > arr[i] && arr[i] < largest)
         {
             secondLargest = arr[i];
         }
      }
      System.out.println(secondLargest);
   }
}