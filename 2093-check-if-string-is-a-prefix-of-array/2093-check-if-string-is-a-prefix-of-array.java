class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();

        for (String word : words) {
            if (word.length() > n-i) break;
            for (char ch : word.toCharArray()) {
                if (i == n) break;
                if (s.charAt(i) == ch) i++;
                else return false;
            }
        }

        return i == n;
    }
}