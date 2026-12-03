//Dynamic Array implementation (expand array size without using ArrayList)
class Demo15 {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30};

        //increas array size by 1
        int newArr[] = new int[arr.length + 1];
 
        //colpy  old element
        for(int i=0; i<arr.length; i++)
        {
           newArr[i] = arr[i];
        }
 
        // Insert new element
        newArr[newArr.length-1] = 40;	
  

        for(int i=0; i<newArr.length; i++)
        {
          System.out.print(newArr[i]+" ");
        }
       
    }
}