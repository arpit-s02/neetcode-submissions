class Solution {
    double getMedianOfSingleArray(int[] nums1, int[] nums2) {
        if(nums1.length == 0 && nums2.length == 0) {
            return -1;
        }

        if(nums1.length == 0) {
            int n = nums2.length;

            if(nums2.length % 2 == 0) {
                int idx1 = (n - 1) / 2;
                int idx2 = n / 2;

                return ((double) nums2[idx1] + nums2[idx2]) / 2;
            }
            else {
                int idx = n / 2;

                return nums2[idx];
            }
        }

        if(nums2.length == 0) {
            int n = nums1.length;

            if(nums1.length % 2 == 0) {
                int idx1 = (n - 1) / 2;
                int idx2 = n / 2;

                return ((double) nums1[idx1] + nums1[idx2]) / 2;
            }
            else {
                int idx = n / 2;

                return nums1[idx];
            }
        }

        return -1;
    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if(nums1.length == 0 || nums2.length == 0) {
            return getMedianOfSingleArray(nums1, nums2);
        }

        int[] primary = nums1.length >= nums2.length ? nums1 : nums2;
        int[] secondary = primary == nums1 ? nums2 : nums1;
        int start = 0;
        int end = primary.length - 1;
        int elementsInLeftHalf = (primary.length + secondary.length) / 2;

        while(start <= end) {
            int mid = start + (end - start) / 2;
            int leftHalfElementsFromPrimary = mid + 1;

            if(leftHalfElementsFromPrimary > elementsInLeftHalf) {
                end = mid - 1;
                continue;
            }

            if(leftHalfElementsFromPrimary + secondary.length < elementsInLeftHalf) {
                start = mid + 1;
                continue;
            }

            int primaryPartIdx = mid;
            int secondaryPartIdx = elementsInLeftHalf - leftHalfElementsFromPrimary - 1;

            int primaryLeftLargestElement = primaryPartIdx >= 0 
                ? primary[primaryPartIdx]
                : Integer.MIN_VALUE;

            int primaryRightSmallestElement = primaryPartIdx < primary.length - 1
                ? primary[primaryPartIdx + 1]
                : Integer.MAX_VALUE;

            int secondaryLeftLargestElement = secondaryPartIdx >= 0 
                ? secondary[secondaryPartIdx]
                : Integer.MIN_VALUE;

            int secondaryRightSmallestElement = secondaryPartIdx < secondary.length - 1
                ? secondary[secondaryPartIdx + 1]
                : Integer.MAX_VALUE;

            if(primaryLeftLargestElement > secondaryRightSmallestElement) {
                end = mid - 1;
                continue;
            }

            if(secondaryLeftLargestElement > primaryRightSmallestElement) {
                start = mid + 1;
                continue;
            }

            if((primary.length + secondary.length) % 2 != 0) {
                return Math.min(primaryRightSmallestElement, secondaryRightSmallestElement);
            }
            else {
                int leftMax = Math.max(primaryLeftLargestElement, secondaryLeftLargestElement);
                int rightMin = Math.min(primaryRightSmallestElement, secondaryRightSmallestElement);

                return ((double) leftMax + rightMin) / 2;
            }
        }

        if(start >= primary.length) {
            int primaryLeftLargestElement = Integer.MIN_VALUE;
            int primaryRightSmallestElement = primary[0];
            int secondaryLeftLargestElement = secondary[secondary.length - 1];
            int secondaryRightSmallestElement = Integer.MAX_VALUE;

            if((primary.length + secondary.length) % 2 != 0) {
                return Math.min(primaryRightSmallestElement, secondaryRightSmallestElement);
            }
            else {
                int leftMax = Math.max(primaryLeftLargestElement, secondaryLeftLargestElement);
                int rightMin = Math.min(primaryRightSmallestElement, secondaryRightSmallestElement);

                return ((double) leftMax + rightMin) / 2;
            }

        }
        else {
            int primaryLeftLargestElement = primary[primary.length - 1];
            int primaryRightSmallestElement = Integer.MAX_VALUE;
            int secondaryLeftLargestElement = Integer.MIN_VALUE;
            int secondaryRightSmallestElement = secondary[0];

            if((primary.length + secondary.length) % 2 != 0) {
                return Math.min(primaryRightSmallestElement, secondaryRightSmallestElement);
            }
            else {
                int leftMax = Math.max(primaryLeftLargestElement, secondaryLeftLargestElement);
                int rightMin = Math.min(primaryRightSmallestElement, secondaryRightSmallestElement);

                return ((double) leftMax + rightMin) / 2;
            }
        }
    }
}
