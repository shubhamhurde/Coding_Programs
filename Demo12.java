//print alternate element (1st,3rd,5th..) of an array
class Demo12
{
   public static void main(String[] args)
   {
       int[] arr = {10, 20, 30, 40, 50, 60, 70, 80};
      
       for(int i=0; i<=arr.length-1; i=i+2)
       {
                System.out.print(arr[i]+" ");
       }
   }
}
