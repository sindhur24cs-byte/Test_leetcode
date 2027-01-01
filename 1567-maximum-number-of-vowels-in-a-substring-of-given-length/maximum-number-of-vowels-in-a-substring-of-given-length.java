class Solution {
    public int maxVowels(String s, int k) {

        int count = 0;

        // Calculate vowels in first window
        for (int i = 0; i < k; i++) {

            char ch = s.charAt(i);

            if (ch == 'a' || ch == 'e' ||
                ch == 'i' || ch == 'o' ||
                ch == 'u') {

                count++;
            }
        }

        int maxCount = count;

        // Slide the window
        for (int i = k; i < s.length(); i++) {

            // Add incoming character
            char add = s.charAt(i);

            if (add == 'a' || add == 'e' ||
                add == 'i' || add == 'o' ||
                add == 'u') {

                count++;
            }

            // Remove outgoing character
            char remove = s.charAt(i - k);

            if (remove == 'a' || remove == 'e' ||
                remove == 'i' || remove == 'o' ||
                remove == 'u') {

                count--;
            }

            maxCount = Math.max(maxCount, count);
        }

        return maxCount;
    }
}