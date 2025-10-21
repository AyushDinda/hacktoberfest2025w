class Solution {
    public int lengthOfLastWord(String s) {
        String sStrip=s.strip();
        int n = sStrip.length();
        for(int i = n-2;i>=0;i--){
            if(sStrip.charAt(i)==' '){
                return n-1-i;
            }
        }
        return n;
    }
}
