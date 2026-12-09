class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[123][123];
        for (char[] m : mappings) map[m[0]][m[1]] = true;

        int n = s.length();
        int m = sub.length();
        for (int i = 0, j = m-1; j < n; i++, j++) {
            int k = i;
            boolean check = true;
            while (k <= j) {
                if (s.charAt(k) != sub.charAt(k-i) && !map[sub.charAt(k-i)][s.charAt(k)]) break;
                k++;
            }
            if (k > j) return true; 
        }

        return false;
    }
}