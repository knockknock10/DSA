class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long ans = 1;
        for(int i=0;i<nums.length;i++){
            nums[i] = Math.abs(nums[i]);
        }
        Arrays.sort(nums);
        return 100000L*nums[n-1]*nums[n-2];
    }
}
