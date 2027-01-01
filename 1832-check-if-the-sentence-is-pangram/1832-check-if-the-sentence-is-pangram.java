class Solution {
    public boolean checkIfPangram(String sentence) {
        HashMap<Character,Integer> map = new HashMap<>();
        int[] count = new int[26];
        for(int i=0;i<sentence.length();i++){
            int n = sentence.charAt(i)-'a';
            count[n]++;
        }

        for(int i=0;i<count.length;i++){
            if(count[i]==0){
                return false;
            }
        }
        return true;
    }
}