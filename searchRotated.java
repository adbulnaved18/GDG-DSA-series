class searchRotated {
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (nums[mid] == target)
                return mid;

            if (nums[left] <= nums[mid]) {
                if (target >= nums[left] && target < nums[mid])
                    right = mid - 1;
                else
                    left = mid + 1;
            } else {
                if (target > nums[mid] && target <= nums[right])
                    left = mid + 1;
                else
                    right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        searchRotated obj = new searchRotated();

        int[] nums1 = {4,5,6,7,0,1,2};
        int target1 = 0;
        System.out.println(obj.search(nums1, target1));

        int[] nums2 = {4,5,6,7,0,1,2};
        int target2 = 3;
        System.out.println(obj.search(nums2, target2));
    }
}
 
