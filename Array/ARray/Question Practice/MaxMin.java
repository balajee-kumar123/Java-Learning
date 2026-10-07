public class MaxMin {
    public static void main(String[] args) {

        int[] array = {544,65,7,64,5,67,7,865,65,45,767,77,665,768,46,3,546,245};
        
        int max = array[0];
        int min = array[0];
        for(int i = 0; i < array.length;i++) {
            
            // int min = 544;
            

            
            if (max < array[i]) {
                max = array[i];
                
            }
            
            if (min > array[i]) {
                min = array[i];
                
            }
            
             
            
            
        }
        System.out.println(max);
        System.out.println(min);
        
        
    }
    
}