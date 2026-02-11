class searchRotated2 {
    public boolean search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (nums[mid] == target)
                return true;

            if (nums[left] == nums[mid] && nums[mid] == nums[right]) {
                left++;
                right--;
            } 
            else if (nums[left] <= nums[mid]) {
                if (target >= nums[left] && target < nums[mid])
                    right = mid - 1;
                else
                    left = mid + 1;
            } 
            else {
                if (target > nums[mid] && target <= nums[right])
                    left = mid + 1;
                else
                    right = mid - 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        searchRotated2 obj = new searchRotated2();

        int[] nums1 = {2,5,6,0,0,1,2};
        int target1 = 0;
        System.out.println(obj.search(nums1, target1));

        int[] nums2 = {2,5,6,0,0,1,2};
        int target2 = 3;
        System.out.println(obj.search(nums2, target2));
    }
}
 