class Solution {
    public String longestPalindrome(String s) {
        StringBuilder sb = new StringBuilder("^#");
        for (char c : s.toCharArray()) sb.append(c).append('#');
        sb.append('$');
        char[] t = sb.toString().toCharArray();

        int n = t.length;
        int[] p = new int[n];          // p[i] = palindrome radius at i in t
        int center = 0, right = 0;

        for (int i = 1; i < n - 1; i++) {
            if (i < right) {
                p[i] = Math.min(right - i, p[2 * center - i]);
            }
            while (t[i + 1 + p[i]] == t[i - 1 - p[i]]) {
                p[i]++;
            }
            if (i + p[i] > right) {
                center = i;
                right = i + p[i];
            }
        }

        int maxLen = 0, ci = 0;
        for (int i = 1; i < n - 1; i++) {
            if (p[i] > maxLen) { maxLen = p[i]; ci = i; }
        }
        int start = (ci - maxLen) / 2;   // map back to the original string
        return s.substring(start, start + maxLen);
    }
}