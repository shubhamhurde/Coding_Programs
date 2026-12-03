//sort an array using merge sort
import java.util.Arrays;
class Demo21
{
   public static void main(String[] args)
   {
       int[] arr = {50, 20, 40, 10, 30};
        divide(arr, 0, arr.length-1);
        System.out.println(Arrays.toString(arr));

   }
   static void divide(int arr[], int low, int high)
   {
     //Base condition
        if(low >= high)
        {
           return;
        }
        
        int mid = (low + high)/2;
        
        //divide left part
        divide(arr, low, mid);

        //divide right part
        divide(arr, mid+1, high);
       
        //merge both parts
        merge(arr, low, mid, high);
   }
   static void merge(int arr[], int low, int mid, int high)
   {
      int[] temp = new int[high - low + 1];
      int i = low;
      int j = mid+1;
      int k = 0;
     
     //compare both parts
     while(i <= mid && j <= high)
       {
        if(arr[i]<arr[j])
        {
           temp[k]=arr[i];
           i++;
           k++;
        }
        else
        {
           temp[k]=arr[j];
           j++;;
           k++;
        }
      }
      //remaining left part
      while(i <= mid)
      {
         temp[k] = arr[i];
         i++;
         k++;
      }
      //remaining right part
      while(j <= high)
      {
         temp[k] = arr[j];
         j++;
         k++;
      }
      //copy temp into original array
       for(int x=0; x<temp.length; x++)
       {
          arr[low + x] = temp[x];
       }
   }
}