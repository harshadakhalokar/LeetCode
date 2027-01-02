class Solution {
    public int secondHighest(String s) {
        HashSet<Character> set = new HashSet<>();

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                if(!set.contains(s.charAt(i))){
                    set.add(s.charAt(i));
                }
            }
        }

        Character[] arr = set.toArray(new Character[0]);

        if(set.size()<2){
            return -1;
        }

        Arrays.sort(arr);

        int ans = arr[arr.length-2]-'0';

        return ans;
    }
}