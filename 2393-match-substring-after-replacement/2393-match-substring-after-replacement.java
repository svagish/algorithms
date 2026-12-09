class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map = new boolean[123][123];
        for (char[] m : mappings) map[m[0]][m[1]] = true;

        int n = s.length();
        int m = sub.length();
        
        for (int i = 0, j = m-1; j < n; i++, j++) {
            boolean check = true;
            for (int k = i; k <= j; k++) {
                char a = sub.charAt(k-i);
                char b = s.charAt(k); 
                if (a != b && !map[a][b]){
                    check = false;
                    break;
                } 
            }
            if (check) return true; 
        }

        return false;
    }
}