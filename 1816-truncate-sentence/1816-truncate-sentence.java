class Solution {
    public String truncateSentence(String s, int k) {
        String ans = "";
        int space = 0;
        int words = 0;
        int i=0;
        while(space < k-1){
            if(s.charAt(i)==' '){
                space++;
            }
            ans+=s.charAt(i);
            i++;
        }

        while(i<s.length() && s.charAt(i)!=' '){
            ans+=s.charAt(i);
            i++;
        }
        return ans;
    }
}