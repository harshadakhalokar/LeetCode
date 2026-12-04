class Solution {
    public int firstMatchingIndex(String s) {
        int i=0;
        int j=s.length()-1;
        while(i>=0 && j>=0 && i<=j){
            if(s.charAt(i)==s.charAt(j)){
                return i;
            }
            i++;
            j--;
        }
        return -1;
    }
}