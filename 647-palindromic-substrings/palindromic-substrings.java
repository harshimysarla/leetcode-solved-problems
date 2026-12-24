class Solution {
    public int countSubstrings(String s) {
        int n=0;
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                String res=s.substring(i,j+1);
                if(isPalindrome(res)){
                    n++;
                }
            }
        }
        return n;
    }
    public boolean isPalindrome(String res){
        boolean b=true;
        if(res.length()==1){
            return b;
        }
        int left=0;
        int right=res.length()-1;
        while(left<right){
            if(res.charAt(left)!=res.charAt(right)){
                b=false;
            }
            left++;
            right--;
        }
        return b;
    }
}