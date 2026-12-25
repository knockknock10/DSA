class Solution {
    public int maxProduct(int[] nums) {
        int ans = Integer.MIN_VALUE;
        int leftans = 1,rightans = 1;
        for(int i=0;i<nums.length;i++){
            if(leftans==0) leftans = 1;
            if(rightans==0) rightans = 1;
            leftans = leftans*nums[i];
            rightans = rightans*nums[nums.length-i-1];
            ans = Math.max(ans,Math.max(leftans,rightans));
        }
        return ans;
    }
}
