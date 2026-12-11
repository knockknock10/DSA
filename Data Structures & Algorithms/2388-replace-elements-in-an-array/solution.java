class Solution {
    public int[] arrayChange(int[] nums, int[][] o) {
        Map<Integer,Integer> e = new HashMap<>();
        for(int i=o.length-1;i>=0;i--)
            e.put(o[i][0],e.getOrDefault(o[i][1],o[i][1]));
        for(int i=0;i<nums.length;i++)
            nums[i] = e.getOrDefault(nums[i],nums[i]);
        return nums;
    }
}
