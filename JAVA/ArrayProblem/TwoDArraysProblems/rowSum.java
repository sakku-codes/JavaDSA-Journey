public class rowSum {
    public static void main(String[] args) {
        int[][] matrix = { { 1, 2, 4 },
                { 3, 7, 6 },
                { 5, 7, 8 } };
        int sum = 0;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                sum += matrix[i][j];
            }
        }

        System.out.println("the sum of the rows : " + sum);
    }
}
