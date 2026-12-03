//Identify and print dublicate elements in an array
class Demo13
{
   public static void main(String args[])
   {
      int[] arr = {10, 20, 30, 20, 40, 10, 50};
 
      System.out.println("Dubnlicate elements: ");
      
      for(int i=0; i<=arr.length-1; i++)
      {
         for(int j = i+1; j<=arr.length-1; j++)
         {
            if(arr[i] == arr[j])
            {
               System.out.print(arr[i]+" ");
               break;
            }
         }
      }
   }
}