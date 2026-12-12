class Solution {
    int[] getSortedArray(int[] nums1, int[] nums2) {
        int n  = nums1.length;
        int m = nums2.length;
        int[] result = new int[n + m];
        int left = 0;
        int right = 0;
        int index = 0;

        while(left < n && right < m) {
            if(nums1[left] < nums2[right]) {
                result[index] = nums1[left];
                left++;
            }
            else {
                result[index] = nums2[right];
                right++;
            }
            index++;
        }

        while(left < n) {
            result[index] = nums1[left];
            left++;
            index++;
        }

        while(right < m) {
            result[index] = nums2[right];
            right++;
            index++;
        }

        return result;
    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] sortedArr = getSortedArray(nums1, nums2);
        int arrSize = sortedArr.length;
        int medianFirstIndex = (int) Math.floor((double) (arrSize - 1) / 2);
        int medianSecondIndex = (int) Math.ceil((double) (arrSize - 1) / 2);
        
        if(arrSize == 0) {
            return -1;
        }

        if(arrSize == 1) {
            return sortedArr[0];
        }

        return ((double) (sortedArr[medianFirstIndex]) + (double) (sortedArr[medianSecondIndex])) / (double) (2);
    }
}
