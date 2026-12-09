class Solution {
    static final long M1 = 1_000_000_007L, M2 = 998_244_353L;
    long[] hs1, hs2, ht1, ht2, p1, p2;   // prefix hashes of s and sub, plus powers

    long[] build(String str, long base, long M) {
        long[] H = new long[str.length() + 1];
        for (int i = 0; i < str.length(); i++)
            H[i + 1] = (H[i] * base + (str.charAt(i) - '0' + 1)) % M;
        return H;
    }

    long get(long[] H, long[] P, long M, int l, int r) {   // hash of [l, r)
        long h = (H[r] - H[l] * P[r - l]) % M;
        return h < 0 ? h + M : h;
    }

    // s[a..a+len) == sub[b..b+len), checked with two independent hashes
    boolean same(int a, int b, int len) {
        return get(hs1, p1, M1, a, a + len) == get(ht1, p1, M1, b, b + len)
            && get(hs2, p2, M2, a, a + len) == get(ht2, p2, M2, b, b + len);
    }

    // longest common prefix of s[a..] and sub[b..], at most maxLen
    int lcp(int a, int b, int maxLen) {
        int lo = 0, hi = maxLen;               // largest len where same(...) is true
        while (lo < hi) {
            int mid = (lo + hi + 1) >>> 1;     // upper mid, because lo = mid
            if (same(a, b, mid)) lo = mid;
            else hi = mid - 1;
        }
        return lo;
    }

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length(), m = sub.length();
        if (m > n) return false;

        boolean[][] ok = new boolean[128][128];
        for (char[] mp : mappings) ok[mp[0]][mp[1]] = true;

        Random rnd = new Random();
        long b1 = 1000 + rnd.nextInt(900_000_000);
        long b2 = 1000 + rnd.nextInt(900_000_000);
        p1 = new long[n + 1];
        p2 = new long[n + 1];
        p1[0] = p2[0] = 1;
        for (int i = 0; i < n; i++) {
            p1[i + 1] = p1[i] * b1 % M1;
            p2[i + 1] = p2[i] * b2 % M2;
        }
        hs1 = build(s, b1, M1);  hs2 = build(s, b2, M2);
        ht1 = build(sub, b1, M1); ht2 = build(sub, b2, M2);

        for (int i = 0; i + m <= n; i++) {
            int k = 0;
            boolean good = true;
            while (k < m) {
                k += lcp(i + k, k, m - k);          // skip the matching stretch
                if (k == m) break;                  // everything matched
                char a = sub.charAt(k), b = s.charAt(i + k);
                if (!ok[a][b]) { good = false; break; }
                k++;                                // this mismatch is allowed, move on
            }
            if (good) return true;
        }
        return false;
    }
}