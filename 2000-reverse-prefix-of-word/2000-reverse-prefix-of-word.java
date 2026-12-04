class Solution {
    public String reversePrefix(String word, char ch) {
        StringBuilder st=new StringBuilder();
        for(int i=0;i<word.length();i++){
            char c=word.charAt(i);
            if(c!=ch){
                st.append(c);
            }else{
                st.append(c);
                st.reverse();
                st.append(word.substring(i+1,word.length()));
                break;
            }
        }
       
        return st.toString();
    }
}