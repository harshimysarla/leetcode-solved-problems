class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> a= new ArrayList<>();
        int n=s.length();
        for(int i=0;i<=n-p.length();i++){
            String sub=s.substring(i,i+p.length());
            if(isAnagram(sub,p)){
                a.add(i);
            }
        }
        return a;
        
    }
    public boolean isAnagram(String sub,String p){
        if (sub.length() != p.length()) {
            return false;
        }
        int[] arr = new int[26];
        for (int i = 0; i < sub.length(); i++) {
            arr[sub.charAt(i) - 'a']++;
            arr[p.charAt(i) - 'a']--;
        }
        for (int i = 0; i < 26; i++) {
            if (arr[i] != 0) {
                return false;
            }
        }

        return true;



    }
}