class Solution {
    // public int[] productExceptSelf(int[] nums) {
    //     int len = nums.length;
    //     int[] prefix = new int[len];
    //     int[] postFix = new int[len];

    //     prefix[0] = 1;
    //     for (int i = 1; i < len; i++) {
    //         prefix[i] = prefix[i - 1] * nums[i - 1];
    //     }

    //     postFix[len - 1] = 1;
    //     for (int i = len - 2; i >= 0; i--) {
    //         postFix[i] = postFix[i + 1] * nums[i + 1];
    //     }
        
    //     int[] res = new int[len];

    //     for (int i = 0; i < len; i++) {
    //         res[i] = prefix[i] * postFix[i];
    //     }
    //     return res;
    // }

    public int[] productExceptSelf(int[] nums) {
        int len = nums.length;
        int[] res = new int[len];

        res[0] = 1;

        for (int i = 1; i < len; i++) {
            res[i] = nums[i - 1] * res[ i - 1];
        }

        int postFix = 1;

        for (int i = len - 1; i >= 0; i--) {
            res[i] = res[i] * postFix;
            postFix = postFix * nums[i];
        }
        return res;
    }
}  
