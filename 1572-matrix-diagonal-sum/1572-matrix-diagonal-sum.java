class Solution {
    public int diagonalSum(int[][] mat) {
        int sum=0;
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat.length;j++){
                if(i==j){
                    sum=sum+mat[i][j];
                }
            }
        }
        int m=0;
        int n=mat.length-1;
        while(m>=0 && n>=0){
            if(m!=n){
                sum=sum+mat[m][n];
            }
            m++;
            n--;
        }
        return sum;
    }
}