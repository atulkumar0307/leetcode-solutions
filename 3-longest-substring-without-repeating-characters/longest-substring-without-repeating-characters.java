class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> newStr = new HashSet<>();
        int left = 0;
        int maxCount = 0;
 
        for(int right=0; right<s.length(); right++){
            while(newStr.contains(s.charAt(right))){
                newStr.remove(s.charAt(left));
                left++;
            }
            newStr.add(s.charAt(right));
            maxCount = Math.max(maxCount, newStr.size());
        }
        return maxCount;
    }
}