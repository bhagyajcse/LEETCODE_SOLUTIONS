class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] ans=new int[temperatures.length];
        List<Integer> st=new ArrayList<>();
        for(int i=0;i<temperatures.length;i++){
            while(!st.isEmpty() && temperatures[i]>temperatures[st.get(st.size()-1)]){
                int rem=st.remove(st.size()-1);
                int idx=i-rem;
                ans[rem]=idx;
            }
            st.add(i);
        }
        return ans;
    }
}