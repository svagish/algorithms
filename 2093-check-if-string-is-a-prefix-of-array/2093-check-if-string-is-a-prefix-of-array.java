class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();

        for (String word : words) {
            if (word.length() > n-i) return false;
            for (char ch : word.toCharArray()) {
                if (s.charAt(i) == ch) i++;
                else return false;
            }
            if (i == n) return true;
        }

        return false;
    }
}