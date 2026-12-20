class Solution {
    public boolean isAnagram(String s, String t) {

        // Gurantees lower case letters, able to use fixed-size array length, instead of a HashMap

        if(s.length() != t.length()) // If the strings dont match in length, FALSE
        {
            return false;
        }

        int[] count = new int[26]; // Frequency array
        for(int i = 0; i < s.length(); i++){
            // Whenever a letter pops in s, it increments, but if it also appears in t it increments
            // Realistically if they have the same frequencies, it should = to 0
            count[s.charAt(i) - 'a']++; // Changes into ascii values with 'a'
            count[t.charAt(i) - 'a']--;
        }

        for(int val : count) { // Scan through occurence array, if not 0, then false
            if(val != 0) {
                return false;
            }
        }
        return true;
    }
}
