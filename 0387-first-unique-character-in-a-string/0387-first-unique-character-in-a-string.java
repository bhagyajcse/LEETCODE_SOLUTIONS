class Solution {
    public int firstUniqChar(String s) {
        List<Character> Q=new ArrayList<>();
        HashSet<Character> hash=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Q.contains(c)){
                Q.remove(Character.valueOf(c));
                hash.add(c);
            }
            else{
                Q.add(c);
            }
        }
        while(!Q.isEmpty()){
            char ch = Q.get(0);
            for(int i=0;i<s.length();i++){
                if(s.charAt(i)==ch){
                    if(!hash.contains(ch)){
                        return i;
                    }

                }
            }
            Q.remove(0);
        }
        return -1;
    }
}