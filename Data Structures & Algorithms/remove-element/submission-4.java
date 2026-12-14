class Solution {
    public int removeElement(int[] nums, int val) {
        int start = 0, end = nums.length - 1;
        while (start < end) {
            while (end > 0 && nums[end] == val)
                end--;
            
            if (nums[start] == val) {
                nums[start] = nums[end];
                nums[end] = val;
                end--;
            }

            start++;
        }

        start = 0;
        while (start < nums.length && nums[start] != val) {
            start++;
        }
        return start;

    }
}