class Solution {
    public int nthUglyNumber(int n) {
        int[] arr = new int[n];
        arr[0]=1;

        int p2=0, p3=0, p5=0;

        for(int i=1;i<n;i++){
            int a=arr[p2]*2;
            int b=arr[p3]*3;
            int c=arr[p5]*5;

            int next=Math.min(a,Math.min(b,c));

            arr[i]=next;
            
            if(next==a){
                p2++;
            }
            if(next==b){
                p3++;
            }
            if(next==c){
                p5++;
            }
        }
        return arr[n-1];
    }
}