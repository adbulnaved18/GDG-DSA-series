class Solution {
    public int findPeakElement(int[] nums) {
        int left = 0, right = nums.length - 1;

        while (left < right) {
            int mid = (left + right) / 2;

            if (nums[mid] > nums[mid + 1])
                right = mid;
            else
                left = mid + 1;
        }
        return left;
    }

    public static void main(String[] args) {
        Solution obj = new Solution();

        int[] nums1 = {1,2,3,1};
        System.out.println(obj.findPeakElement(nums1));

        int[] nums2 = {1,2,1,3,5,6,4};
        System.out.println(obj.findPeakElement(nums2));

        int[] nums3 = {1};
        System.out.println(obj.findPeakElement(nums3));
    }
}

