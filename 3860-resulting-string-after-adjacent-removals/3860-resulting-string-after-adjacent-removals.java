class Solution {
    public String resultingString(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (sb.isEmpty()) sb.append(ch);
            else {
                int top = (int)(sb.charAt(sb.length()-1))-'a';
                int c = (int)(ch)-'a';
                if ((top+1) % 26 == c || (top-1+26) % 26 == c) sb.deleteCharAt(sb.length()-1);
                else sb.append(ch);
            }
        }

        return sb.toString();

    }
}