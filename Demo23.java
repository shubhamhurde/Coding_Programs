//FIND THE FIRST AND LAST OCCURANCEINDEX OF AN ELEMENT USING LINEAR SEARCH

class Demo23
{
    public static void main(String[] args)
    {
       int[] arr = {1, 3, 5, 5, 5, 5, 67, 123, 125};
       int target = 5;
    
       int first = -1; 
       int last = -1;

       for(int i=0; i<=arr.length-1; i++)
       {
          if(arr[i] == target)
          {
             if(first == -1)
             {
               first = i;
             }
             last = i;
          }
       }
            System.out.println("starting index is: "+first);
            System.out.println("starting index is: "+last);
    }
}