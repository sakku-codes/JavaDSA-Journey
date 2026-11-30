public class colSum {
    public static void main(String[] args) {
        int[][] matrix = { {2,4,5},
                    {4,6,5},
                {6,8,7}};

        int sum = 0;
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[i].length; j++){
                sum += matrix[j][i];
            }
        }
    }
}
