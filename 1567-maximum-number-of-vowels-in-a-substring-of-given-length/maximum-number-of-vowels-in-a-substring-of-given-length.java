class Solution {
    public int maxVowels(String s, int k) {
        int count = 0;
        for(int i=0; i<k; i++){
            char ch = s.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                count++;
            }
        }
        int maxCount = count;
        for(int i=k; i<s.length(); i++){
            char incomingChar = s.charAt(i);
            if(incomingChar == 'a' || incomingChar == 'e' || incomingChar == 'i' || incomingChar == 'o' || incomingChar == 'u'){
                count++;
            }
            char goingChar = s.charAt(i-k);
            if(goingChar == 'a' || goingChar == 'e' || goingChar == 'i' || goingChar == 'o' || goingChar == 'u'){
                count--;
            }
            maxCount = Math.max(count, maxCount);
        }

        return maxCount;
    }
}