class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int n: nums) {
            freqMap.put(n, freqMap.getOrDefault(n, 0)+ 1);
        }

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(Comparator.comparingInt((int[] a) -> a[1]).reversed());
        for (Map.Entry<Integer, Integer> key: freqMap.entrySet()) {
            maxHeap.offer(new int[] {key.getKey(), key.getValue()});
        }

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            if (!maxHeap.isEmpty()) {
                result[i] = maxHeap.poll()[0];
            }
        }
        return result;
    }
}
