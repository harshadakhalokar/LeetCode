class Solution {
    public int[][] transpose(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int[][] t_matrix=new int[n][m]; 
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                t_matrix[j][i]=matrix[i][j];
            }
        }  
        return t_matrix; 
    }
}