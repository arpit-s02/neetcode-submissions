class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] primary = nums1.length < nums2.length ? nums1 : nums2;
        int[] secondary = primary == nums1 ? nums2 : nums1;
        int totalLeftHalfElements = (nums1.length + nums2.length + 1) / 2;
        int start = 0;
        int end = primary.length;

        while(start <= end) {
            int partitionPri = start + (end - start) / 2;
            int partitionSec = totalLeftHalfElements - partitionPri;

            int priLeftMax = partitionPri == 0
                ? Integer.MIN_VALUE
                : primary[partitionPri - 1];

            int priRightMin = partitionPri == primary.length
                ? Integer.MAX_VALUE
                : primary[partitionPri];

            int secLeftMax = partitionSec == 0
                ? Integer.MIN_VALUE
                : secondary[partitionSec - 1];

            int secRightMin = partitionSec == secondary.length
                ? Integer.MAX_VALUE
                : secondary[partitionSec];

            if(priLeftMax <= secRightMin && secLeftMax <= priRightMin) {
                if((primary.length + secondary.length) % 2 != 0) {
                    return Math.max(priLeftMax, secLeftMax);
                }
                else {
                    int leftMax = Math.max(priLeftMax, secLeftMax);
                    int rightMin = Math.min(priRightMin, secRightMin);

                    return (leftMax + rightMin) / 2.0;
                }
            }

            if(priLeftMax > secRightMin) {
                end = partitionPri - 1;
            }
            else{
                start = partitionPri + 1;
            }
        }

        return -1;
    }
}
