class Solution {
    public boolean backspaceCompare(String s, String t) {
        StringBuilder st1=new StringBuilder();
        StringBuilder st2=new StringBuilder();
        boolean equal=false;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!(ch=='#')){
                st1.append(ch);
            }
            else{
                if(!st1.isEmpty()){
                    st1.deleteCharAt(st1.length()-1);
                }
            }
        }
        for(int i=0;i<t.length();i++){
            char ch=t.charAt(i);
            if(!(ch=='#')){
                st2.append(ch);
            }
            else{
                if(!st2.isEmpty()){
                    st2.deleteCharAt(st2.length()-1);
                }
            }
        }
        String s1=st1.toString();
        String s2=st2.toString();
        if(s1.equals(s2)){
            return true;
        }
        return false;
    }
}