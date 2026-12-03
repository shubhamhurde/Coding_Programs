//implement linear search on an array
class Demo16
{
    public static void main(String args[])
    {
       int[] arr = {10, 20, 30, 40, 50};

        int target = 30;
        int index = -1;

        for(int i=0; i<arr.length-1; i++)
        {
           if(target == arr[i])
           { 
               index = i;
               break;
           }
        }

       if(index != -1)
       {
         System.out.println("Element found at index: "+index);
       }
       else
       { 
         System.out.println("Element is not found");
       }
    }
}