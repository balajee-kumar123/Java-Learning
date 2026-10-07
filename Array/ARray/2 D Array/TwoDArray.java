public class TwoDArray {

    public static void main(String[] args) {
        int[][] Array1 = new int[2][3];
        Array1[0][0] = 1;
        Array1[0][1] = 2;
        Array1[0][2] = 3;
        Array1[1][0] = 4;
        Array1[1][1] = 5;
        Array1[1][2] = 6;

        // System.out.print(Array1[0][0]);
        // System.out.print(Array1[0][1]);
        // System.out.println(Array1[0][2]);
        // System.out.print(Array1[1][0]);
        // System.out.print(Array1[1][1]);
        // System.out.print(Array1[1][2]);

        int[][] array2 = {{4,5,7},{6,7,8},{4,5,7}};
        // System.out.println(array2.length);
        // System.out.println(array2[1].length);

        for (int i = 0; i < array2.length;i++){
            for (int j=0;j<array2[i].length;j++){
                System.out.print(array2[i][j] + " ");

            }
            System.out.println();

        }


        
}

    
}