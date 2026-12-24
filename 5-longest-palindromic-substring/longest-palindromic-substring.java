class Solution {
    public String longestPalindrome(String s) {
        int n=0;
        String ans="";
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                String res=s.substring(i,j+1);
                if(res.length()>=n && isPalindrome(res)){
                    n=res.length();
                    ans=res;
                }

            }
        }
        return ans;
        
    }
    public boolean isPalindrome(String res){
        int left=0;
        int right=res.length()-1;
        boolean b=true;
        while(left<right){
            if(res.charAt(left)!=res.charAt(right)){
                b=false;
                break;
            }
            left++;
            right--;
        }
        return b;
    }
}