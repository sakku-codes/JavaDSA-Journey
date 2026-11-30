public class waveSum {
    public static void main(String[] args) {
        int[][] matrix = {
                { 2, 4, 6 },
                { 4, 7, 8 },
                { 9, 6, 4 }
        };
        for(int i=0;i<matrix.length;i++){
            if(i%2 == 0){
                for(int j=0; j<matrix[i].length; j++){
                    System.out.println(matrix[j][i]);
                }
            }
            else{
                for(int j=matrix[i].length-1;j>=0;j--){
                    System.out.println(matrix[j][i]);
                }
                
            }
        }
    }
}
