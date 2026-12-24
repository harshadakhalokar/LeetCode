class Solution {
    public int findGCD(int[] nums) {
        int max = nums[0];
        int min = nums[0];

        for(int i=1;i<nums.length;i++){
            if(max < nums[i]){
                max = nums[i];
            }
            
            if(min > nums[i]){
                min = nums[i];
            }
        }

        int curr = min;

        while(curr > 0){
            if(min%curr==0 && max%curr==0){
                return curr;
            }
            curr--;
        }
        return 1;
    }
    
}