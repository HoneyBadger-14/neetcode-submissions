class Solution {

    public String encode(List<String> strs) {
            StringBuilder result = new StringBuilder();

            for (String s: strs) {
                result.append(s.length()).append("#").append(s);
            }
            return result.toString();
    }

    public List<String> decode(String str) {
            List<String> result = new ArrayList<>();

            int i = 0;
            while (i < str.length()) {
                int j = i;
                while (str.charAt(j) != '#') { // Find the end of string
                    j++;
                }
                int length = Integer.parseInt(str.substring(i, j));
                i = j + 1; // skip the # to reach the start of the string
                j = i + length; // Compute the exclusive end index
                result.add(str.substring(i, j));
                i = j; // Move to the next length
            }
            return result;
    }
}
