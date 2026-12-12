class Solution {
    public List<List<Integer>> combinationSum(int[] c, int t) {
        List<List<Integer>> ans = new ArrayList<>();
        helper(c,t,0,0,new ArrayList<>(),ans);
        return ans;
    }
    private void helper(int[] c,int t,int i,int total,List<Integer> temp,List<List<Integer>> ans){
        if(total==t) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        if(total>t || i>=c.length){
            return;
        }
        temp.add(c[i]);
        helper(c,t,i,total+c[i],temp,ans);
        temp.removeLast();
        helper(c,t,i+1,total,temp,ans);
    }
}
