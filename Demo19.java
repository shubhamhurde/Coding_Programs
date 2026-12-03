//sort an array using selenction sort
class Demo19
{
    public static void main(String[] args)
    { 
         int[] arr = {50, 20, 40, 10, 30};
       
         for(int i=0; i<arr.length-1; i++)
         {
             int minIndex = i;
           
             for(int j=i+1; j<arr.length-1; j++)
             {
                if(arr[j] < arr[i]){
                   minIndex = j;
                }
             }
          
            int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
         }
        
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}