
import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> ans = new ArrayList<>();

        int n = s.length();
        int m = p.length();

        if (m > n) {
            return ans;
        }

        int[] count1 = new int[26];
        int[] count2 = new int[26];

        for (int i = 0; i < m; i++) {
            count1[p.charAt(i) - 'a']++;
            count2[s.charAt(i) - 'a']++;
        }

        for (int i = 0; i <= n - m; i++) {

            if (Arrays.equals(count1, count2)) {
                ans.add(i);
            }

            if (i < n - m) {
                count2[s.charAt(i) - 'a']--;
                count2[s.charAt(i + m) - 'a']++;
            }
        }

        return ans;
    }
}
