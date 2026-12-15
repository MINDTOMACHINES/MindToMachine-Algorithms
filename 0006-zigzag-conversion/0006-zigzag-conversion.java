class Solution {
    public String convert(String s, int numRows) {
        int n = s.length();
        if (numRows == 1 || numRows >= n) return s;

        int cycle = 2 * (numRows - 1);
        StringBuilder result = new StringBuilder(n);

        for (int r = 0; r < numRows; r++) {
            for (int j = r; j < n; j += cycle) {
                result.append(s.charAt(j));                  // vertical char

                int diag = j + cycle - 2 * r;                // diagonal char
                if (r != 0 && r != numRows - 1 && diag < n) {
                    result.append(s.charAt(diag));
                }
            }
        }
        return result.toString();
    }
}