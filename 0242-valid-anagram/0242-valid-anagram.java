class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length()!=t.length()){
            //not anagram
            return false;
        }
        //array to count frequency
        int[] arr = new int[26];
        for(int i=0;i<s.length();i++){
            arr[s.charAt(i) - 'a']++;
            arr[t.charAt(i) - 'a']--;
        }
        // if not 0
        for(int count : arr){
            if (count !=0){
                return false;
            }
        }
        return true;
    }
}