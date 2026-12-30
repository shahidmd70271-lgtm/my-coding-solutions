class Solution {
    public char repeatedCharacter(String s) {
        HashSet<Character> set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            if(set.contains(a)){
                return a;
            }
            set.add(a);
        }
        return 'v';
    }
}