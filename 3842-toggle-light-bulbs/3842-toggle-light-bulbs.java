class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] b = new boolean[101];
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<b.length;i++){
            b[i]=false;
        }

        for(int i=0;i<bulbs.size();i++){
            if(b[bulbs.get(i)]==false){
                b[bulbs.get(i)]=true;
            }
            else{
                b[bulbs.get(i)]=false;
            }
        }

        for(int i=0;i<b.length;i++){
            if(b[i]==true){
                list.add(i);
            }
        }

        return list;
    }
}