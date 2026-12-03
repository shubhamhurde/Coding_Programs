//how to find maximum and munumum element from array.
class Demo1
{
    public static void main(String[] args)
    {
        int[] arr = {10, 5, 25, 3, 40, 8};
        
        int min = arr[0];
        int max = arr[0];
        
        for(int i=1; i<=arr.length-1; i++)
        {
          if(min > arr[i])
          {
             min = arr[i];
          }
         
          if(max < arr[i])
          {
             max = arr[i];
          }
        }
        System.out.println("Maximum number "+max);
        System.out.println("Mnimum number "+min);
    }
}
