class Solution {
        public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] freqMap = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freqMap[s.charAt(i) - 'a']++;
            freqMap[t.charAt(i) - 'a']--;
        }

        for (int n: freqMap) {
            if (n != 0) {
                return false;
            }
        }
        return true;
    }
    
    // public boolean isAnagram(String s, String t) {
    //     Map<Character, Integer> freqMap = new HashMap<>();

    //     for (char c: s.toCharArray()) {
    //         freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
    //     }

    //     for (char c: t.toCharArray()) {
    //         if(freqMap.containsKey(c)) {
    //             if (freqMap.get(c) == 1) {
    //                 freqMap.remove(c);
    //             } else {
    //                 freqMap.put(c, freqMap.get(c) - 1);
    //             }
    //         } else {
    //             return false;
    //         }
    //     }
    //     return freqMap.isEmpty();
    // }
}
