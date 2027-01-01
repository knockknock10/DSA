class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean [] dp = new boolean[s.length()+1];
        dp[0] = true;
        for(int i = 1;i<=s.length();i++){
            for(String w:wordDict){
                int pre = i-w.length();
                if(pre>=0 && dp[pre] && s.substring(pre,i).equals(w)){
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }
}
