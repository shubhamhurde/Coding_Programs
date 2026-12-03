//program to calculate the product of all elements in an array
class Demo11
{
   public static void main(String[] args)
   {
      int[] arr = {2, 3, 4, 5};

      int product = 1;
   
      for(int i=0; i<=arr.length-1; i++)
      {
         product *= arr[i];
      }
      
      System.out.println("product of all element: "+product);
   }
}
