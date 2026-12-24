public class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> h = new HashSet<>();

        int left=0;
        int ans=0;
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            if(!h.contains(ch)){
                h.add(ch);
            }else{
                while(h.contains(ch)){
                    h.remove(s.charAt(left));
                    left++;
                }
                h.add(ch);
            }
            ans=Math.max(ans,right-left+1);
        }
        return ans;
    }


}
