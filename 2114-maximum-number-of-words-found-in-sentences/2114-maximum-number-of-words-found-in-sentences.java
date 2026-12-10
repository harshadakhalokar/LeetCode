class Solution {
    public int mostWordsFound(String[] sentences) {
        int max=0;
        for(int i=0;i<sentences.length;i++){
            String sen = sentences[i];
            int space=0;
            int words=0;
            for(int j=0;j<sen.length();j++){
                if(sen.charAt(j)==' '){
                    space++;
                }
            }
            words=space+1;
            max=Math.max(max,words);
        }
        return max;
    }
}