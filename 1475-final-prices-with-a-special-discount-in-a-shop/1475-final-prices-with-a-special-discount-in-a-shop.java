class Solution {
    public int[] finalPrices(int[] prices) {

        List<Integer> st=new ArrayList<>();
        int[] ans=new int[prices.length];

        for(int i=0;i<prices.length;i++){
            int num=prices[i];
            boolean found=false;

            for(int j=i+1;j<prices.length;j++){
                if (prices[i]>=prices[j]){
                    st.add(prices[i]-prices[j]);
                    found=true;
                    break;
                }
            }

            if(!found){
                st.add(num);
            }
        }

        for(int i=0;i<st.size();i++){
            ans[i]=st.get(i);
        }

        return ans;
    }
}
