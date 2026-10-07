public class NoOfOccur {
    public static void main(String[] args) {
        
        int[] array = {83,44,445,34,3,4,32,34,34,344,3,4,344,5,5,4,3,4,44,5,5,4,3,34,4,4,43,4,4454,45,44,5,43,4,54,3,4,54,33,445,4,3,5,557,567,45,6556,78,6,67,76,6,55,5,6,6,5,5,5,6,6,6,5,4,4,5};

        int NoOfOccur = 0;
        for (int i = 0; i < array.length;i++) {
            if (array[i] == 4) {
                NoOfOccur++;
            }
        }
        System.out.println(NoOfOccur);
    }   
    
}
