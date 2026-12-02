class Solution {
    public int commonFactors(int a, int b) {
        int smallest = 0;
        if(a>b){
            smallest=b;
        }
        else{
            smallest=a;
        }
        int count=0;
        for(int i=1;i<=smallest;i++){
            if(a%i==0 && b%i==0){
                count++;
            }
        }
        return count;
    }
}