class Solution {

    public int sum(int n){
        if(n==0) {
            return 0;
        }

        return n+sum(n-1);
    }

    public int missingNumber(int[] nums){

        int max=nums.length;

        int total=sum(max);

        int actual=0;

        for(int i=0;i<nums.length;i++){
            actual+=nums[i];
        }

        return total-actual;
    }
}