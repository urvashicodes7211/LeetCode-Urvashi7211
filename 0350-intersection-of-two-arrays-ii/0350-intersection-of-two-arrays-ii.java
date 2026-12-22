class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int[] ans = new int[1000];
        int k = 0;

        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                if (nums1[i] == nums2[j]) {
                    ans[k] = nums1[i];
                    k++;
                    nums2[j] = -1;
                    break;
                }
            }
        }

        return java.util.Arrays.copyOf(ans, k);
    }
}