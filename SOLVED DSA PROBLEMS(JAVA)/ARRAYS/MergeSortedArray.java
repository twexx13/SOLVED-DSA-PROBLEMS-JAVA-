class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int left = m - 1;
        int right = n - 1;
        int k = m + n - 1;
        while (left >= 0 && right >= 0) {
            if (nums1[left] > nums2[right]) {
                int temp = nums1[left];
                nums1[k] = nums1[left];
                left--;
            } else {
                nums1[k] = nums2[right];
                right--;
            }
            k--;
        }
        while (right >= 0) {
            nums1[k] = nums2[right];
            right--;
            k--;
        }
        Arrays.sort(nums1);
        Arrays.sort(nums2);
    }
}