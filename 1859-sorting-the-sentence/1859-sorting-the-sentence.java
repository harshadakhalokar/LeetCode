class Solution {
    public String sortSentence(String s) {
        String[] arr=s.split(" ");
        String[] ans=new String[arr.length];

        for(int i=0;i<arr.length;i++){
            String word=arr[i];
            int pos=word.charAt(word.length()-1)-'0';

            ans[pos-1]=word.substring(0,word.length()-1);
        }
        return String.join(" ",ans);
    }
}