class Solution {
    int countFreq(int[] arr, int target) {
        int count = 0;
        for (int num : arr) {
            if (num == target) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Solution obj = new Solution();
        int[] arr = {1, 2, 3, 2, 4, 2, 5};
        int target = 2;
        System.out.println(obj.countFreq(arr, target));
    }
}
