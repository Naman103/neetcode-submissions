class Solution {
    public int removeElement(int[] nums, int val) {
        int tracker = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val)
                nums[tracker++] = nums[i];
        }

        return tracker;
    }
}