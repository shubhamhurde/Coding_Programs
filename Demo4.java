//How to count the Frequency of a specific element in an array?
class Demo4
{
    public static void main(String[] args)
    {
       int[] arr = {10, 20, 10, 30, 10, 40, 20};

       int target = 10; 
       int count = 0;
       
       for(int i=0; i<=arr.length-1; i++)
       { 
          if(target == arr[i])
             count++;
       }
       System.out.println("Frequency of target is "+count);
    } 
}