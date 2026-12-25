class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] count=new int[101];
        
        for(int i=0;i<logs.length;i++){
            count[logs[i][0]-1950]++;
            count[logs[i][1]-1950]--;
        }

        int curr=0;
        int max=0;
        int year=1950;

        for(int i=0;i<count.length;i++){
            curr+=count[i];

            if(max<curr){
                max=curr;
                year=1950+i;
            }
        }
        return year;
    }
}