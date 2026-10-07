public class SumAndAvg {
    public static void main(String[] args) {
        int[] arr = ArrayUtility.arrayInput();

        int index = 0;
        float sum = 0;
        while (index < arr.length) {
            
            sum = sum + arr[index];
            
            index++;
            
        }
        System.out.println("SUM = " +sum);
        System.out.println("Average = " +(sum / arr.length));
        
    }
    
}
