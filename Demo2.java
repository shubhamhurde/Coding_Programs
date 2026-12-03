//Program to calculate the sum and Average of all elements in an array
class Demo2
{
  public static void main(String args[])
  {
      int[] arr = {10, 5, 25, 3, 40, 8};
   
      int sum = 0;
     
      for(int i=0; i<=arr.length-1; i++)
      {
         sum +=arr[i]; 
      }

      double avg = (double)sum / arr.length;

      System.out.println("sum of elements: "+sum);
      System.out.println("avg of ekements: "+avg);
  }
}