class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int food = 0;
        for (int i = 0; i < arr.length; i++) {
            char ch = arr[i];
            if (ch == 'H') {
                // check if cant feed
                char left = i-1 >= 0 ? arr[i-1] : 'X';
                char right = i+1 < arr.length ? arr[i+1] : 'X';
                if ((left == 'H' || left == 'X') && (right == 'H' || right == 'X')) return -1;

                // check if feeding not necessary
                if (left == 'F' || right == 'F') continue;
                
                // feed
                if (right == '.') {
                    arr[i+1] = 'F';
                }
                else {
                    arr[i-1] = 'F';
                }
                
                food++;
            }
        }

        return food;
    }
}