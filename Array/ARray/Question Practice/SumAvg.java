public class SumAvg {
    public static void main(String[] args) {
        
        int[] num = {7,8,9,76,98,54,78};

        int sum = 0;
        for(int i = 0; i<num.length;i++) {
            
            sum += num[i];
        }
        System.out.println("sum = " + sum);
        System.out.println("Average = " + (sum/num.length));

    }

    
}