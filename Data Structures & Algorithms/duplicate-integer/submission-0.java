class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> uniqSet = new HashSet<>();

        for (int n: nums) {
            if (uniqSet.contains(n)) {
                return true;
            }
            uniqSet.add(n);
        }
        return false;
    }
}