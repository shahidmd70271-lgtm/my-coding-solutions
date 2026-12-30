class Solution {
    public boolean areOccurrencesEqual(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            map.put(a,map.getOrDefault(a,0)+1);
        }
        int x=map.get(s.charAt(0));
        for(int i:map.values()){
                if(i!=x){
                    return false;
                }
        }
        
        return true;
    }
}