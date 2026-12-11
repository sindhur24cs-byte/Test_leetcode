class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // afterPrefix[i] = smallest index in t after matching s[0..i] in order, or m + 1 if impossible
        int[] afterPrefix = new int[n];
        int tPtr = 0;
        for (int i = 0; i < n; i++) {
            while (tPtr < m && t.charAt(tPtr) != s.charAt(i)) {
                tPtr++;
            }
            if (tPtr < m) {
                tPtr++;
                afterPrefix[i] = tPtr;
            } else {
                afterPrefix[i] = m + 1;
            }
        }

        // 0 replacements needed
        if (afterPrefix[n - 1] <= m) {
            return true;
        }

        // earliestStart[i] = smallest starting index in t needed to match suffix s[i..n-1], or m + 1 if impossible
        int[] earliestStart = new int[n + 1];
        earliestStart[n] = m;
        int rPtr = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (rPtr >= 0 && t.charAt(rPtr) != s.charAt(i)) {
                rPtr--;
            }
            if (rPtr >= 0) {
                earliestStart[i] = rPtr;
                rPtr--;
            } else {
                earliestStart[i] = m + 1;
            }
        }

        // Try replacing s[i] (1 replacement)
        for (int i = 0; i < n; i++) {
            int prefixEnd = (i == 0) ? 0 : afterPrefix[i - 1];
            if (prefixEnd >= m) {
                continue;
            }
            if (i == n - 1) {
                return true;
            }
            int suffixStart = earliestStart[i + 1];
            if (suffixStart < m && suffixStart >= i + 1 && prefixEnd < suffixStart) {
                return true;
            }
        }

        return false;
    }
}