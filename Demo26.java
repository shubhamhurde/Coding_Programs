//Find the first and last position of an element in a sorted array using binary search
class Demo26
{
     public static void main(String args[])
     {
        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 8;
        
        int first = findFirst(nums, target);
        int last = findLast(nums, target);
        
        System.out.println("First position: "+first+" and "+"Last position: "+last);
     }

     static int findFirst(int[] nums, int target)
     {
         int left = 0;
         int right = nums.length-1;
         int ans = -1;
       
         while(left <= right)
         {
            int mid = left + (right - left)/2;
            if(nums[mid] == target)
            {
               ans = mid;
               right = mid-1;
            }
            else if(nums[mid] < target)
            {
              left = mid+1;
            }
            else 
            {
              right = mid-1;
            }
         }
         return ans;
     }
 
      static int findLast(int[] nums, int target)
      {
         int left = 0;
         int right = nums.length-1;
         int ans = -1;
         
         while(left <= right)
         {
            int mid = left + (right - left) / 2;
            if(nums[mid] == target)
            {
               ans = mid;
               left = mid+1;
            }
            else if(nums[mid] < target)
            {
               left = mid+1;
            }
            else
            {
               right = mid-1;
            }
         }
         return ans;
      }

}