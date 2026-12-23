class Solution {
    public long appealSum(String s) {
         int n = s.length();
        long ans = 0;
        
        // Stores the last seen index for each character 'a' - 'z'
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        for (int i = 0; i < n; i++) {
            int charIdx = s.charAt(i) - 'a';
            
            // Number of valid start positions * number of valid end positions
            long leftChoices = i - lastSeen[charIdx];
            long rightChoices = n - i;
            
            ans += leftChoices * rightChoices;
            
            // Update the last seen index of the current character
            lastSeen[charIdx] = i;
        }

        return ans;
    }
}