class Solution {
    public String replaceDigits(String s) {
        char[] a = s.toCharArray();
        for(int i=1;i<a.length;i+=2){
                a[i] = (char) (a[i]+a[i-1]-'0');
        }
        return new String(a);
    }
}
