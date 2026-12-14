class Solution {
    public int maxRepeating(String sequence, String word) {
        int w = word.length();
        int s = sequence.length();
        int ans = 0;
    
        for (int i = 0; i <= s - w; i++) {
            int count = 0;
            int j = i;

            while (j + w <= s &&
                   sequence.substring(j, j + w).equals(word)) {
                count++;
                j += w;
            }

            ans = Math.max(ans, count);
        }
        return ans;
    }
}