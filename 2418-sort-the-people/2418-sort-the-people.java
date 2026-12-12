class Solution {
    public String[] sortPeople(String[] names, int[] heights) {

        for(int i=1;i<heights.length;i++){
            int key_h=heights[i];
            String key_n=names[i];
            int j=i-1;
            while(j>=0 && key_h>heights[j]){
                heights[j+1]=heights[j];
                names[j+1]=names[j];
                j--;
            }
            heights[j+1]=key_h;
            names[j+1]=key_n;
        }

        return names;
    }
}