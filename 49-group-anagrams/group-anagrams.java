
import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();
        //first to visit all nodes

        for(int i = 0; i < strs.length; i++) {

            String s = strs[i];

            int count[] = new int[26];
            //here we will count characters

            for(int j = 0; j < s.length(); j++) {
                char ch = s.charAt(j);
                count[ch - 'a']++;
            }
            //: Convert frequency array into a key

            String key = Arrays.toString(count);
            //: Check whether the key already exists

            if(!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            map.get(key).add(s);
        }

        return new ArrayList<>(map.values());
    }
}
