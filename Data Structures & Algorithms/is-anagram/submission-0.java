class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()) // If the strings dont match in length
        {
            return false;
        }

        int[] count = new int[26];
        for(int i = 0; i < s.length(); i++){
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for(int val : count) {
            if(val != 0) {
                return false;
            }
        }
        return true;
    }
}
