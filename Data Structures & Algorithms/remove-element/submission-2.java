class Solution {
    public int removeElement(int[] nums, int val) {
         if(nums == null || nums.length == 0) {
            return 0;
        }

      int left = -1;
        int right = -1;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == val) {
                if (left == -1) {
                    left = i;
                    right = i;
                } else {
                    right++;
                }

            } else {
                if (left > -1) {
                    int temp = nums[left];
                    nums[left] = nums[i];
                    nums[i] = temp;
                    left++;
                    right++;
                }
            }
        }
        if(left == -1) {
            return nums.length;
        }
        return left;
    }
}