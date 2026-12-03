//sort an array using insertion sort
class Demo
{
    public static void main(String[] args)
    {
       int arr[] = {12, 11, 13, 5, 6, 1 ,15};
 
       for(int i=0; i<arr.length; i++)
       {
          for(int j=i+1; j<arr.length; j++)
          {
            if(arr[i] > arr[j])
            {
               int temp = arr[j];
               arr[j] = arr[i];
               arr[i] = temp;
            }
          }
       }
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}