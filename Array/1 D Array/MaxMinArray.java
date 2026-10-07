public class MaxMinArray {
    public static void main(String[] args) {
        int[] arr1 = ArrayUtility.arrayInput();
        if (arr1.length == 0) {
            System.out.println("Array value is given 0");
            return;
                
        }
        
        int max = arr1[0];
        int min = Integer.MAX_VALUE;
        int i = 0;

        while (i < arr1.length) {
            if (max < arr1[i]) {
                max = arr1[i];
                
            }
            else if (min > arr1[i]) {
                min = arr1[i];
                
            }
            
            i++;           
        }
        
        System.out.println("Max value of Array = " + max);
        System.out.println("Min value of Array = " + min);
    }
    
}
